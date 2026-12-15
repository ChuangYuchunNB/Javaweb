package com.example.dao.impl;

import com.example.base.MyBatisUtil;
import com.example.dao.KnowledgePointDao;
import com.example.entity.KnowledgePoint;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * 知识点 Dao 实现类：基于 MyBatis 调用 KnowledgePointMapper.xml 中的 SQL。
 * 每个方法都"开 session -> 调 SQL -> 关 session"，简单直观。
 */
public class KnowledgePointDaoImpl implements KnowledgePointDao {

    /** Mapper 命名空间前缀，必须与 KnowledgePointMapper.xml 的 namespace 一致 */
    private static final String NS = "com.example.dao.KnowledgePointDao.";

    @Override
    public List<KnowledgePoint> findAll() {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findAll");
        }
    }

    @Override
    public KnowledgePoint findById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findById", id);
        }
    }

    @Override
    public int insert(KnowledgePoint knowledgePoint) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.insert(NS + "insert", knowledgePoint);
        }
    }

    @Override
    public int update(KnowledgePoint knowledgePoint) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.update(NS + "update", knowledgePoint);
        }
    }

    @Override
    public int deleteById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.delete(NS + "deleteById", id);
        }
    }

    @Override
    public List<KnowledgePoint> findByCourseId(Long courseId) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByCourseId", courseId);
        }
    }

    @Override
    public List<KnowledgePoint> findByParentId(Long parentId) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByParentId", parentId);
        }
    }

    @Override
    public int countByCourseId(Long courseId) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "countByCourseId", courseId);
        }
    }
}
