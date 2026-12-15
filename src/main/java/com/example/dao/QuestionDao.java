package com.example.dao;

import com.example.base.BaseDao;
import com.example.entity.Question;

import java.util.List;

/**
 * 题目 Dao 接口。
 * 通用 CRUD 来自 BaseDao；题目特有的操作（按知识点、按课程、按难度查询和数量统计）在这里额外声明。
 */
public interface QuestionDao extends BaseDao<Question> {

    /**
     * 按知识点查询题目（练习出题用）
     *
     * @param kpId 知识点主键，对应 t_knowledge_point.id
     * @return 按 id 升序排列的题目列表，没有则返回空集合
     */
    List<Question> findByKpId(Long kpId);

    /**
     * 按课程查询题目
     *
     * @param courseId 课程主键，对应 t_course.id
     * @return 该课程下的题目列表，没有则返回空集合
     */
    List<Question> findByCourseId(Long courseId);

    /**
     * 按知识点 + 难度查询题目（难度筛选用）
     *
     * @param kpId       知识点主键，对应 t_knowledge_point.id
     * @param difficulty 难度等级 1~5
     * @return 符合条件的题目列表，没有则返回空集合
     */
    List<Question> findByKpIdAndDifficulty(Long kpId, Integer difficulty);

    /**
     * 统计某知识点下的题目数量
     *
     * @param kpId 知识点主键，对应 t_knowledge_point.id
     * @return 题目条数，没有时返回 0
     */
    int countByKpId(Long kpId);
}
