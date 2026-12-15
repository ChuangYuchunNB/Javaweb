package com.example.service.impl;

import com.example.dao.CourseDao;
import com.example.dao.KnowledgePointDao;
import com.example.dao.PracticeRecordDao;
import com.example.dao.QuestionDao;
import com.example.dao.QuestionOptionDao;
import com.example.dao.impl.CourseDaoImpl;
import com.example.dao.impl.KnowledgePointDaoImpl;
import com.example.dao.impl.PracticeRecordDaoImpl;
import com.example.dao.impl.QuestionDaoImpl;
import com.example.dao.impl.QuestionOptionDaoImpl;
import com.example.entity.Course;
import com.example.entity.KnowledgePoint;
import com.example.entity.PracticeRecord;
import com.example.entity.Question;
import com.example.entity.QuestionOption;
import com.example.service.PracticeService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 在线练习业务实现类。
 * 依赖多个 Dao：题目、选项、答题记录、课程、知识点，把它们组合成"选知识点 → 出题 → 判题 → 记记录"的流程。
 */
public class PracticeServiceImpl implements PracticeService {

    /** 题目状态：1 上架（只有上架题目才允许出现在练习里） */
    private static final int QUESTION_STATUS_PUBLISHED = 1;

    /** 知识点状态：1 启用（停用的知识点不再给学生出题） */
    private static final int KP_STATUS_ENABLED = 1;

    /** 答题记录来源常量已上移到 PracticeService 接口（SOURCE_NORMAL / SOURCE_WRONG_REDO），供 Controller 使用 */

    /** 题型：2 多选（多选判题不区分选项顺序） */
    private static final int TYPE_MULTI_CHOICE = 2;

    private final QuestionDao questionDao = new QuestionDaoImpl();
    private final QuestionOptionDao questionOptionDao = new QuestionOptionDaoImpl();
    private final PracticeRecordDao practiceRecordDao = new PracticeRecordDaoImpl();
    private final CourseDao courseDao = new CourseDaoImpl();
    private final KnowledgePointDao knowledgePointDao = new KnowledgePointDaoImpl();

    @Override
    public Map<Course, List<KnowledgePoint>> loadCourseKpMap() {
        // 先一次性取出全部知识点，再按课程分组，避免"每门课查一次库"
        List<KnowledgePoint> allKps = knowledgePointDao.findAll();
        Map<Course, List<KnowledgePoint>> result = new LinkedHashMap<>();
        for (Course course : courseDao.findAll()) {
            List<KnowledgePoint> kps = new ArrayList<>();
            for (KnowledgePoint kp : allKps) {
                if (course.getId().equals(kp.getCourseId()) && isEnabled(kp)) {
                    kps.add(kp);
                }
            }
            result.put(course, kps);
        }
        return result;
    }

    @Override
    public List<Question> pickQuestions(Long kpId, Integer difficulty) {
        List<Question> result = new ArrayList<>();
        if (kpId == null) {
            return result;
        }
        List<Question> source = (difficulty == null
                ? questionDao.findByKpId(kpId)
                : questionDao.findByKpIdAndDifficulty(kpId, difficulty));
        for (Question question : source) {
            // 下架题目（status = 0）不进入练习
            if (question.getStatus() != null && question.getStatus() == QUESTION_STATUS_PUBLISHED) {
                result.add(question);
            }
        }
        return result;
    }

    @Override
    public List<QuestionOption> optionsOf(Long questionId) {
        if (questionId == null) {
            return new ArrayList<>();
        }
        return questionOptionDao.findByQuestionId(questionId);
    }

    @Override
    public boolean checkAnswer(Long questionId, String userAnswer) {
        Question question = (questionId == null ? null : questionDao.findById(questionId));
        if (question == null || question.getAnswer() == null) {
            return false;
        }
        String user = (userAnswer == null ? "" : userAnswer.trim());
        if (user.isEmpty()) {
            // 学生没选任何选项直接提交，按答错处理
            return false;
        }
        if (question.getQuestionType() != null && question.getQuestionType() == TYPE_MULTI_CHOICE) {
            // 多选：标准答案可能是 "A,B" 也可能是 "AB"，统一归一化后比较，避免格式差异误判
            return normalizeChoice(question.getAnswer()).equals(normalizeChoice(user));
        }
        return question.getAnswer().trim().equalsIgnoreCase(user);
    }

    @Override
    public PracticeRecord recordAnswer(Long userId, Question question, String userAnswer, boolean correct, int source) {
        PracticeRecord record = new PracticeRecord();
        record.setUserId(userId);
        record.setQuestionId(question.getId());
        // 课程与知识点在记录里冗余一份，阶段 6 做聚合统计时不必再联表
        record.setCourseId(question.getCourseId());
        record.setKpId(question.getKpId());
        record.setUserAnswer(userAnswer == null ? "" : userAnswer);
        record.setIsCorrect(correct ? 1 : 0);
        record.setCostSeconds(0);
        record.setSource(source);
        record.setPracticeTime(new Date());
        practiceRecordDao.insert(record);
        return record;
    }

    /** 知识点是否启用；status 为 null 时按停用处理，避免空指针 */
    private boolean isEnabled(KnowledgePoint kp) {
        return kp.getStatus() != null && kp.getStatus() == KP_STATUS_ENABLED;
    }

    /** 多选答案归一化：只保留字母、转大写、排序后拼接（"B,A" 与 "ab" 都会变成 "AB"） */
    private String normalizeChoice(String answer) {
        char[] chars = answer.replaceAll("[^A-Za-z]", "").toUpperCase().toCharArray();
        Arrays.sort(chars);
        return new String(chars);
    }
}
