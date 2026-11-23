package com.example.dao.impl;

import com.example.base.MyBatisUtil;
import com.example.dao.UserDao;
import com.example.entity.User;
import org.apache.ibatis.session.SqlSession;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户 Dao 实现类：基于 MyBatis 调用 UserMapper.xml 中的 SQL。
 * 每个方法都"开 session -> 调 SQL -> 关 session"，简单直观。
 */
public class UserDaoImpl implements UserDao {

    /** Mapper 命名空间前缀，必须与 UserMapper.xml 的 namespace 一致 */
    private static final String NS = "com.example.dao.UserDao.";

    @Override
    public List<User> findAll() {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findAll");
        }
    }

    @Override
    public User findById(Integer id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findById", id);
        }
    }

    @Override
    public int insert(User user) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.insert(NS + "insert", user);
        }
    }

    @Override
    public int update(User user) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.update(NS + "update", user);
        }
    }

    @Override
    public int deleteById(Integer id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.delete(NS + "deleteById", id);
        }
    }

    @Override
    public User findByUsernameAndPassword(String username, String password) {
        // 两个参数用 Map 传递，key 与 SQL 中的 #{username} / #{password} 对应
        Map<String, Object> params = new HashMap<>();
        params.put("username", username);
        params.put("password", password);
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findByUsernameAndPassword", params);
        }
    }
}