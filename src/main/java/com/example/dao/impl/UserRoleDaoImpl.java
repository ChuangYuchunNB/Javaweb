package com.example.dao.impl;

import com.example.base.MyBatisUtil;
import com.example.dao.UserRoleDao;
import com.example.entity.UserRole;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * 用户-角色关联 Dao 实现类：基于 MyBatis 调用 UserRoleMapper.xml 中的 SQL。
 * 每个方法都"开 session -> 调 SQL -> 关 session"，简单直观。
 */
public class UserRoleDaoImpl implements UserRoleDao {

    /** Mapper 命名空间前缀，必须与 UserRoleMapper.xml 的 namespace 一致 */
    private static final String NS = "com.example.dao.UserRoleDao.";

    @Override
    public List<UserRole> findAll() {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findAll");
        }
    }

    @Override
    public UserRole findById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findById", id);
        }
    }

    @Override
    public int insert(UserRole userRole) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.insert(NS + "insert", userRole);
        }
    }

    @Override
    public int update(UserRole userRole) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.update(NS + "update", userRole);
        }
    }

    @Override
    public int deleteById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.delete(NS + "deleteById", id);
        }
    }

    @Override
    public List<UserRole> findByUserId(Long userId) {
        // 单参数直接传，SQL 中用 #{userId} 取值
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByUserId", userId);
        }
    }

    @Override
    public int deleteByUserId(Long userId) {
        // 单参数直接传，SQL 中用 #{userId} 取值
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.delete(NS + "deleteByUserId", userId);
        }
    }
}
