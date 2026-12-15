package com.example.service;

import com.example.base.BaseDao;
import com.example.entity.Question;

import java.util.List;

/**
 * 题目业务接口。
 * 继承 BaseDao<Question> 拥有通用 CRUD，额外提供按知识点 / 课程 / 难度检索题目和数量统计的能力。
 */
public interface QuestionService extends BaseDao<Question> {

    /**
     * 取某个知识点下的题目，作为练习出题的题源
     *
     * @param kpId 知识点主键
     */
    List<Question> findByKpId(Long kpId);

    /**
     * 取某门课程的全部题目，用于课程题目管理列表
     *
     * @param courseId 课程主键
     */
    List<Question> findByCourseId(Long courseId);

    /**
     * 在某个知识点下按难度挑题，供练习时做难度筛选
     *
     * @param kpId       知识点主键
     * @param difficulty 难度等级 1~5
     */
    List<Question> findByKpIdAndDifficulty(Long kpId, Integer difficulty);

    /**
     * 统计知识点下的题目数量，删除知识点前据此判断是否还有题目引用
     *
     * @param kpId 知识点主键
     */
    int countByKpId(Long kpId);
}
