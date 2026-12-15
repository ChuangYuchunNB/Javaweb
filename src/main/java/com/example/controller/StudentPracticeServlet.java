package com.example.controller;

import com.example.entity.KnowledgePoint;
import com.example.entity.Question;
import com.example.entity.User;
import com.example.service.KnowledgePointService;
import com.example.service.PracticeService;
import com.example.service.QuestionService;
import com.example.service.impl.KnowledgePointServiceImpl;
import com.example.service.impl.PracticeServiceImpl;
import com.example.service.impl.QuestionServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学生端「在线练习」控制器。
 *
 * 路由（@WebServlet 通配 + getPathInfo() 二级分发，沿用前几个阶段的写法）：
 *   GET  /student/practice/list      选择知识点（按课程分组）
 *   GET  /student/practice/start     开始一轮练习（把本轮题目 id 顺序表放进 session）；
 *                                    带 kpId 按知识点出题，带 questionId 则只练这一道题（错题重练）
 *   GET  /student/practice/do        显示当前这道题
 *   POST /student/practice/submit    提交作答（判题 + 写记录）
 *   GET  /student/practice/feedback  显示上一题的对错与解析
 *   GET  /student/practice/summary   本轮成绩
 *   GET  /student/practice/quit      放弃本轮
 *
 * session key 命名约定（统一 practice 前缀，避免与其他模块撞名）：
 *   practiceKpId         本轮练习的知识点ID（Long）
 *   practiceQuestionIds  本轮题目 id 顺序表（List&lt;Long&gt;）
 *   practiceIndex        下一题下标，数值上等于"已答题数"（Integer）
 *   practiceCorrectCount 本轮答对题数（Integer）
 *   practiceSource       本轮来源（Integer）：1 普通练习，2 错题重做，写入答题记录的 source 列
 *   practiceLastResult   上一题判题结果（Map：question / userAnswer / correct / correctAnswer / analysis）
 *
 * 为什么要放 session：本轮已答题目、得分是"一次练习会话"的临时状态，写库反而更复杂；
 * 页面跳转一律 PRG（POST 之后重定向到 GET），避免刷新重复提交写重复记录。
 */
@WebServlet("/student/practice/*")
public class StudentPracticeServlet extends HttpServlet {

    /** 本轮练习的知识点ID */
    private static final String KEY_KP_ID = "practiceKpId";
    /** 本轮题目 id 顺序表 */
    private static final String KEY_QUESTION_IDS = "practiceQuestionIds";
    /** 下一题下标（= 已答题数） */
    private static final String KEY_INDEX = "practiceIndex";
    /** 本轮答对题数 */
    private static final String KEY_CORRECT = "practiceCorrectCount";
    /** 本轮来源：1 普通练习，2 错题重做 */
    private static final String KEY_SOURCE = "practiceSource";
    /** 上一题判题结果 */
    private static final String KEY_LAST_RESULT = "practiceLastResult";

    /** 学生端 JSP 所在目录 */
    private static final String VIEW_DIR = "/WEB-INF/views/student/";

    private final PracticeService practiceService = new PracticeServiceImpl();
    private final QuestionService questionService = new QuestionServiceImpl();
    private final KnowledgePointService knowledgePointService = new KnowledgePointServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String path = pathInfo(req);
        if ("/start".equals(path)) {
            // 两种入口：kpId 按知识点出整轮题；questionId 只练一道（错题本"重练本题"）
            if (req.getParameter("questionId") != null) {
                startByQuestion(req, resp);
            } else {
                startByKp(req, resp);
            }
        } else if ("/do".equals(path)) {
            showQuestion(req, resp);
        } else if ("/feedback".equals(path)) {
            showFeedback(req, resp);
        } else if ("/summary".equals(path)) {
            showSummary(req, resp);
        } else if ("/quit".equals(path)) {
            quit(req, resp);
        } else {
            toSelectPage(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        if ("/submit".equals(pathInfo(req))) {
            submit(req, resp);
        } else {
            resp.sendRedirect(contextPath(req) + "/student/practice/list");
        }
    }

    /** 选择知识点：把"课程 → 知识点"结构交给 JSP 分组渲染 */
    private void toSelectPage(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("courseKpMap", practiceService.loadCourseKpMap());
        req.getRequestDispatcher(VIEW_DIR + "practice-select.jsp").forward(req, resp);
    }

    /** 开始一轮练习（按知识点）：出题结果（id 顺序表）与计分状态都放进 session */
    private void startByKp(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Long kpId = parseLong(req.getParameter("kpId"));
        Integer difficulty = parseDifficulty(req.getParameter("difficulty"));
        List<Question> questions = practiceService.pickQuestions(kpId, difficulty);
        if (questions.isEmpty()) {
            resp.sendRedirect(contextPath(req) + "/student/practice/list?error=noQuestion");
            return;
        }
        List<Long> ids = new ArrayList<>();
        for (Question question : questions) {
            ids.add(question.getId());
        }
        initRound(req.getSession(), kpId, ids, PracticeService.SOURCE_NORMAL);
        resp.sendRedirect(contextPath(req) + "/student/practice/do");
    }

    /** 开始一轮"单题重练"（错题本入口）：本轮只有这一道题，记录来源标记为错题重做 */
    private void startByQuestion(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        Question question = questionService.findById(parseLong(req.getParameter("questionId")));
        if (question == null || question.getStatus() == null || question.getStatus() != 1) {
            resp.sendRedirect(contextPath(req) + "/student/wrong/list?error=notFound");
            return;
        }
        List<Long> ids = new ArrayList<>();
        ids.add(question.getId());
        initRound(req.getSession(), question.getKpId(), ids, PracticeService.SOURCE_WRONG_REDO);
        resp.sendRedirect(contextPath(req) + "/student/practice/do");
    }

    /** 初始化本轮练习的 session 状态：题目顺序表、下标、答对数、来源 */
    private void initRound(HttpSession session, Long kpId, List<Long> ids, int source) {
        session.setAttribute(KEY_KP_ID, kpId);
        session.setAttribute(KEY_QUESTION_IDS, ids);
        session.setAttribute(KEY_INDEX, 0);
        session.setAttribute(KEY_CORRECT, 0);
        session.setAttribute(KEY_SOURCE, source);
        session.removeAttribute(KEY_LAST_RESULT);
    }

    /** 显示当前这道题；题目做完或本轮不存在时转去成绩页 / 选择页 */
    private void showQuestion(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        List<Long> ids = questionIds(session);
        int index = indexOf(session);
        if (ids.isEmpty() || index >= ids.size()) {
            resp.sendRedirect(contextPath(req) + "/student/practice/summary");
            return;
        }
        Question question = questionService.findById(ids.get(index));
        if (question == null) {
            // 题目可能被教师删掉了，直接结束本轮，避免死循环
            resp.sendRedirect(contextPath(req) + "/student/practice/summary");
            return;
        }
        req.setAttribute("question", question);
        req.setAttribute("optionList", practiceService.optionsOf(question.getId()));
        req.setAttribute("seq", index + 1);
        req.setAttribute("total", ids.size());
        req.setAttribute("currentKp", findKp(session));
        req.getRequestDispatcher(VIEW_DIR + "practice-question.jsp").forward(req, resp);
    }

    /** 提交作答：判题（Service）→ 写记录（Service）→ 更新 session → 重定向到结果页 */
    private void submit(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession();
        User user = currentUser(req);
        List<Long> ids = questionIds(session);
        int index = indexOf(session);
        if (user == null) {
            resp.sendRedirect(contextPath(req) + "/login");
            return;
        }
        if (ids.isEmpty() || index >= ids.size()) {
            resp.sendRedirect(contextPath(req) + "/student/practice/summary");
            return;
        }
        Question question = questionService.findById(ids.get(index));
        if (question == null) {
            resp.sendRedirect(contextPath(req) + "/student/practice/summary");
            return;
        }
        String userAnswer = joinAnswers(req.getParameterValues("answer"));
        boolean correct = practiceService.checkAnswer(question.getId(), userAnswer);
        practiceService.recordAnswer(user.getId(), question, userAnswer, correct, sourceOf(session));
        session.setAttribute(KEY_INDEX, index + 1);
        session.setAttribute(KEY_CORRECT, correctCount(session) + (correct ? 1 : 0));
        session.setAttribute(KEY_LAST_RESULT, buildResult(question, userAnswer, correct));
        resp.sendRedirect(contextPath(req) + "/student/practice/feedback");
    }

    /** 结果页：展示上一题对错、正确答案与解析（刷新不会重复写记录） */
    @SuppressWarnings("unchecked")
    private void showFeedback(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        Object value = session.getAttribute(KEY_LAST_RESULT);
        if (!(value instanceof Map)) {
            resp.sendRedirect(contextPath(req) + "/student/practice/do");
            return;
        }
        int total = questionIds(session).size();
        int answered = indexOf(session);
        req.setAttribute("result", (Map<String, Object>) value);
        req.setAttribute("seq", answered);
        req.setAttribute("total", total);
        req.setAttribute("finished", answered >= total);
        req.getRequestDispatcher(VIEW_DIR + "practice-feedback.jsp").forward(req, resp);
    }

    /** 本轮成绩：答对 / 已答 / 总题数 / 正确率，展示完清空 session 中的本轮状态 */
    private void showSummary(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        List<Long> ids = questionIds(session);
        if (ids.isEmpty()) {
            resp.sendRedirect(contextPath(req) + "/student/practice/list?error=noSession");
            return;
        }
        int total = ids.size();
        int answered = indexOf(session);
        int correct = correctCount(session);
        req.setAttribute("currentKp", findKp(session));
        req.setAttribute("total", total);
        req.setAttribute("answered", answered);
        req.setAttribute("correct", correct);
        req.setAttribute("rate", total == 0 ? 0 : Math.round(correct * 100f / total));
        clearRound(session);
        req.getRequestDispatcher(VIEW_DIR + "practice-summary.jsp").forward(req, resp);
    }

    /** 放弃本轮：清空 session 状态回选择页 */
    private void quit(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        clearRound(req.getSession());
        resp.sendRedirect(contextPath(req) + "/student/practice/list?msg=quit");
    }

    /** 组装上一题的判题结果，供结果页渲染 */
    private Map<String, Object> buildResult(Question question, String userAnswer, boolean correct) {
        Map<String, Object> result = new HashMap<>();
        result.put("question", question);
        result.put("userAnswer", userAnswer);
        result.put("correct", Boolean.valueOf(correct));
        result.put("correctAnswer", question.getAnswer());
        result.put("analysis", question.getAnalysis());
        return result;
    }

    /** 把表单里勾选的选项拼成一个字符串：单选得到 "A"，多选得到 "AC" */
    private String joinAnswers(String[] values) {
        if (values == null || values.length == 0) {
            return "";
        }
        StringBuilder builder = new StringBuilder();
        for (String value : values) {
            if (value != null) {
                builder.append(value.trim());
            }
        }
        return builder.toString();
    }

    /** 取本轮题目 id 顺序表，没开始过则返回空集合 */
    @SuppressWarnings("unchecked")
    private List<Long> questionIds(HttpSession session) {
        Object value = session.getAttribute(KEY_QUESTION_IDS);
        return (value instanceof List ? (List<Long>) value : new ArrayList<Long>());
    }

    /** 当前下标（已答题数） */
    private int indexOf(HttpSession session) {
        Object value = session.getAttribute(KEY_INDEX);
        return (value instanceof Integer ? ((Integer) value).intValue() : 0);
    }

    /** 当前答对数 */
    private int correctCount(HttpSession session) {
        Object value = session.getAttribute(KEY_CORRECT);
        return (value instanceof Integer ? ((Integer) value).intValue() : 0);
    }

    /** 本轮来源，默认普通练习 */
    private int sourceOf(HttpSession session) {
        Object value = session.getAttribute(KEY_SOURCE);
        return (value instanceof Integer ? ((Integer) value).intValue() : PracticeService.SOURCE_NORMAL);
    }

    /** 按 session 里记录的知识点 id 查出知识点，用于页面展示"正在练习哪个知识点" */
    private KnowledgePoint findKp(HttpSession session) {
        Object value = session.getAttribute(KEY_KP_ID);
        return (value instanceof Long ? knowledgePointService.findById((Long) value) : null);
    }

    /** 清空本轮练习状态 */
    private void clearRound(HttpSession session) {
        session.removeAttribute(KEY_KP_ID);
        session.removeAttribute(KEY_QUESTION_IDS);
        session.removeAttribute(KEY_INDEX);
        session.removeAttribute(KEY_CORRECT);
        session.removeAttribute(KEY_SOURCE);
        session.removeAttribute(KEY_LAST_RESULT);
    }

    /** 当前登录用户，未登录返回 null */
    private User currentUser(HttpServletRequest req) {
        Object value = req.getSession().getAttribute("loginUser");
        return (value instanceof User ? (User) value : null);
    }

    /** 取路径后缀，例如 /student/practice/list -> /list */
    private String pathInfo(HttpServletRequest req) {
        String path = req.getPathInfo();
        return (path == null ? "" : path);
    }

    /** 上下文路径，拼重定向地址用 */
    private String contextPath(HttpServletRequest req) {
        return req.getContextPath();
    }

    /** 解析难度：空串表示"全部难度"，非法或越界一律当作不过滤 */
    private Integer parseDifficulty(String value) {
        Integer difficulty = parseInt(value);
        return (difficulty != null && difficulty >= 1 && difficulty <= 5 ? difficulty : null);
    }

    /** 解析 Long，非法返回 null */
    private Long parseLong(String value) {
        try {
            return (value == null || value.trim().isEmpty() ? null : Long.valueOf(value.trim()));
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /** 解析 Integer，非法返回 null */
    private Integer parseInt(String value) {
        try {
            return (value == null || value.trim().isEmpty() ? null : Integer.valueOf(value.trim()));
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
