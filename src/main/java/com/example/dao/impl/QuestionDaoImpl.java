package com.example.dao.impl;

import com.example.base.MyBatisUtil;
import com.example.dao.QuestionDao;
import com.example.entity.Question;
import org.apache.ibatis.session.SqlSession;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 题目 Dao 实现类：基于 MyBatis 调用 QuestionMapper.xml 中的 SQL。
 * 每个方法都"开 session -> 调 SQL -> 关 session"，简单直观。
 */
public class QuestionDaoImpl implements QuestionDao {

    /** Mapper 命名空间前缀，必须与 QuestionMapper.xml 的 namespace 一致 */
    private static final String NS = "com.example.dao.QuestionDao.";

    @Override
    public List<Question> findAll() {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findAll");
        }
    }

    @Override
    public Question findById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findById", id);
        }
    }

    @Override
    public int insert(Question question) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.insert(NS + "insert", question);
        }
    }

    @Override
    public int update(Question question) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.update(NS + "update", question);
        }
    }

    @Override
    public int deleteById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.delete(NS + "deleteById", id);
        }
    }

    @Override
    public List<Question> findByKpId(Long kpId) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByKpId", kpId);
        }
    }

    @Override
    public List<Question> findByCourseId(Long courseId) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByCourseId", courseId);
        }
    }

    @Override
    public List<Question> findByKpIdAndDifficulty(Long kpId, Integer difficulty) {
        // 两个参数用 Map 传递，key 与 SQL 中的 #{kpId} / #{difficulty} 对应
        Map<String, Object> params = new HashMap<>();
        params.put("kpId", kpId);
        params.put("difficulty", difficulty);
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByKpIdAndDifficulty", params);
        }
    }

    @Override
    public int countByKpId(Long kpId) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "countByKpId", kpId);
        }
    }
}
