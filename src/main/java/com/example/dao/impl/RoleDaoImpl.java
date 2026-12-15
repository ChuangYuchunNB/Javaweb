package com.example.dao.impl;

import com.example.base.MyBatisUtil;
import com.example.dao.RoleDao;
import com.example.entity.Role;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * 角色 Dao 实现类：基于 MyBatis 调用 RoleMapper.xml 中的 SQL。
 * 每个方法都"开 session -> 调 SQL -> 关 session"，简单直观。
 */
public class RoleDaoImpl implements RoleDao {

    /** Mapper 命名空间前缀，必须与 RoleMapper.xml 的 namespace 一致 */
    private static final String NS = "com.example.dao.RoleDao.";

    @Override
    public List<Role> findAll() {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findAll");
        }
    }

    @Override
    public Role findById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findById", id);
        }
    }

    @Override
    public int insert(Role role) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.insert(NS + "insert", role);
        }
    }

    @Override
    public int update(Role role) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.update(NS + "update", role);
        }
    }

    @Override
    public int deleteById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.delete(NS + "deleteById", id);
        }
    }

    @Override
    public Role findByRoleCode(String roleCode) {
        // 单参数直接传，SQL 中用 #{roleCode} 取值
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findByRoleCode", roleCode);
        }
    }

    @Override
    public List<Role> findByUserId(Long userId) {
        // 单参数直接传，SQL 中用 #{userId} 取值
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByUserId", userId);
        }
    }
}
