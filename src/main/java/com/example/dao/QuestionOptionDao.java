package com.example.dao;

import com.example.base.BaseDao;
import com.example.entity.QuestionOption;

import java.util.List;

/**
 * 题目选项 Dao 接口。
 * 通用 CRUD 来自 BaseDao；选项特有的查询（按题目查选项、按题目批量删）在这里额外声明。
 */
public interface QuestionOptionDao extends BaseDao<QuestionOption> {

    /**
     * 查询某道题的全部选项，按 sort_no 升序排列
     *
     * @param questionId 题目ID，对应 t_question_option.question_id
     * @return 选项列表，查不到返回空集合
     */
    List<QuestionOption> findByQuestionId(Long questionId);

    /**
     * 按题目ID删除该题的全部选项（维护题目时先删后插用）
     *
     * @param questionId 题目ID，对应 t_question_option.question_id
     * @return 受影响行数
     */
    int deleteByQuestionId(Long questionId);
}
