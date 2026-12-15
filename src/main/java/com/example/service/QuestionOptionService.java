package com.example.service;

import com.example.base.BaseDao;
import com.example.entity.QuestionOption;

import java.util.List;

/**
 * 题目选项业务接口。
 * 继承 BaseDao<QuestionOption> 拥有通用 CRUD，额外提供"看某题的选项"和"重置某题选项"。
 */
public interface QuestionOptionService extends BaseDao<QuestionOption> {

    /**
     * 查询某道题的全部选项，按 sort_no 升序展示（做题页 / 题目详情页用）
     *
     * @param questionId 题目ID，对应 t_question_option.question_id
     * @return 选项列表，查不到返回空集合
     */
    List<QuestionOption> findByQuestionId(Long questionId);

    /**
     * 清空某道题的全部选项，一般用于编辑题目时先删后插，保证选项与题目一致
     *
     * @param questionId 题目ID，对应 t_question_option.question_id
     * @return 受影响行数
     */
    int deleteByQuestionId(Long questionId);
}
