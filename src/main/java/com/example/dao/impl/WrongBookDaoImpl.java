package com.example.dao.impl;

import com.example.base.MyBatisUtil;
import com.example.dao.WrongBookDao;
import com.example.entity.WrongBook;
import org.apache.ibatis.session.SqlSession;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 错题本 Dao 实现类：基于 MyBatis 调用 WrongBookMapper.xml 中的 SQL。
 * 每个方法都"开 session -> 调 SQL -> 关 session"，简单直观。
 */
public class WrongBookDaoImpl implements WrongBookDao {

    /** Mapper 命名空间前缀，必须与 WrongBookMapper.xml 的 namespace 一致 */
    private static final String NS = "com.example.dao.WrongBookDao.";

    @Override
    public List<WrongBook> findAll() {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findAll");
        }
    }

    @Override
    public WrongBook findById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findById", id);
        }
    }

    @Override
    public int insert(WrongBook wrongBook) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.insert(NS + "insert", wrongBook);
        }
    }

    @Override
    public int update(WrongBook wrongBook) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.update(NS + "update", wrongBook);
        }
    }

    @Override
    public int deleteById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.delete(NS + "deleteById", id);
        }
    }

    @Override
    public List<WrongBook> findByUserId(Long userId) {
        // 单参数直接传递，SQL 中用 #{userId} 取值
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByUserId", userId);
        }
    }

    @Override
    public WrongBook findByUserIdAndQuestionId(Long userId, Long questionId) {
        // 两个参数用 Map 传递，key 与 SQL 中的 #{userId} / #{questionId} 对应
        Map<String, Object> params = new HashMap<>();
        params.put("userId", userId);
        params.put("questionId", questionId);
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findByUserIdAndQuestionId", params);
        }
    }

    @Override
    public int countByUserId(Long userId) {
        // COUNT 查询只返回一个数字，注意拆箱前判 null
        try (SqlSession session = MyBatisUtil.getSession()) {
            Integer count = session.selectOne(NS + "countByUserId", userId);
            return count == null ? 0 : count;
        }
    }
}
