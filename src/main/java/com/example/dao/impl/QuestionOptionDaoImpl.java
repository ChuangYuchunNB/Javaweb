package com.example.dao.impl;

import com.example.base.MyBatisUtil;
import com.example.dao.QuestionOptionDao;
import com.example.entity.QuestionOption;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * 题目选项 Dao 实现类：基于 MyBatis 调用 QuestionOptionMapper.xml 中的 SQL。
 * 每个方法都"开 session -> 调 SQL -> 关 session"，简单直观。
 */
public class QuestionOptionDaoImpl implements QuestionOptionDao {

    /** Mapper 命名空间前缀，必须与 QuestionOptionMapper.xml 的 namespace 一致 */
    private static final String NS = "com.example.dao.QuestionOptionDao.";

    @Override
    public List<QuestionOption> findAll() {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findAll");
        }
    }

    @Override
    public QuestionOption findById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findById", id);
        }
    }

    @Override
    public int insert(QuestionOption questionOption) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.insert(NS + "insert", questionOption);
        }
    }

    @Override
    public int update(QuestionOption questionOption) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.update(NS + "update", questionOption);
        }
    }

    @Override
    public int deleteById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.delete(NS + "deleteById", id);
        }
    }

    @Override
    public List<QuestionOption> findByQuestionId(Long questionId) {
        // 单参数直接传递，SQL 中用 #{questionId} 取值
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByQuestionId", questionId);
        }
    }

    @Override
    public int deleteByQuestionId(Long questionId) {
        // 单参数直接传递，SQL 中用 #{questionId} 取值
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.delete(NS + "deleteByQuestionId", questionId);
        }
    }
}
