package com.example.service;

import com.example.entity.Course;
import com.example.entity.KnowledgePoint;
import com.example.entity.PracticeRecord;
import com.example.entity.Question;
import com.example.entity.QuestionOption;

import java.util.List;
import java.util.Map;

/**
 * 在线练习业务接口。
 *
 * 它不属于"单表 CRUD"，而是把题目、选项、答题记录、课程知识点组合起来的一层编排业务，
 * 因此不继承 BaseDao，只暴露练习场景真正需要的方法。
 *
 * 出题、判题、写记录三个动作都放在这一层，Controller 只负责取参数、转发页面，
 * 保证"判题逻辑不在 Servlet 里"。
 */
public interface PracticeService {

    /** 答题记录来源：1 普通练习 */
    int SOURCE_NORMAL = 1;

    /** 答题记录来源：2 错题重做（阶段 6 错题本的"重练本题"入口） */
    int SOURCE_WRONG_REDO = 2;

    /**
     * 组装"课程 → 该课程下的启用知识点"结构，供学生选知识点页面按课程分组展示。
     * 用 LinkedHashMap 保证展示顺序与课程表一致。
     *
     * @return key 是课程实体，value 是该课程下的知识点列表（可能为空列表）
     */
    Map<Course, List<KnowledgePoint>> loadCourseKpMap();

    /**
     * 挑出本轮练习要做的题目：按知识点取题、只保留上架题目、按题目 id 升序（顺序出题，不随机）。
     *
     * @param kpId       知识点主键
     * @param difficulty 难度 1~5；传 null 表示不按难度过滤
     * @return 题目列表，没有可练习的题时返回空集合
     */
    List<Question> pickQuestions(Long kpId, Integer difficulty);

    /**
     * 取某道题的全部选项（按 sort_no 升序），用于页面渲染 A/B/C/D。
     *
     * @param questionId 题目主键
     * @return 选项列表，查不到返回空集合
     */
    List<QuestionOption> optionsOf(Long questionId);

    /**
     * 判题：把学生作答与题目标准答案比对。
     * 单选/判断按字符串忽略大小写比较；多选不区分选项顺序（AB 与 BA 都算对）。
     *
     * @param questionId 题目主键
     * @param userAnswer 学生提交的答案，多选为多个选项标号拼接
     * @return 答对返回 true，未作答或题目不存在返回 false
     */
    boolean checkAnswer(Long questionId, String userAnswer);

    /**
     * 写一条答题记录（t_practice_record），供阶段 6 的错题本与学习统计使用。
     *
     * @param userId     学生用户ID
     * @param question   刚作答的题目，从中冗余 course_id / kp_id
     * @param userAnswer 学生作答
     * @param correct    是否答对
     * @param source     记录来源：SOURCE_NORMAL 普通练习 / SOURCE_WRONG_REDO 错题重做
     * @return 写入的记录对象（不回填自增主键，本工程不取 generated key）
     */
    PracticeRecord recordAnswer(Long userId, Question question, String userAnswer, boolean correct, int source);
}
