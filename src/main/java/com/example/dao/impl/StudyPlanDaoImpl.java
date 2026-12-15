package com.example.dao.impl;

import com.example.base.MyBatisUtil;
import com.example.dao.StudyPlanDao;
import com.example.entity.StudyPlan;
import org.apache.ibatis.session.SqlSession;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学习计划 Dao 实现类：基于 MyBatis 调用 StudyPlanMapper.xml 中的 SQL。
 * 每个方法都"开 session -> 调 SQL -> 关 session"，简单直观。
 */
public class StudyPlanDaoImpl implements StudyPlanDao {

    /** Mapper 命名空间前缀，必须与 StudyPlanMapper.xml 的 namespace 一致 */
    private static final String NS = "com.example.dao.StudyPlanDao.";

    @Override
    public List<StudyPlan> findAll() {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findAll");
        }
    }

    @Override
    public StudyPlan findById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findById", id);
        }
    }

    @Override
    public int insert(StudyPlan studyPlan) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.insert(NS + "insert", studyPlan);
        }
    }

    @Override
    public int update(StudyPlan studyPlan) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.update(NS + "update", studyPlan);
        }
    }

    @Override
    public int deleteById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.delete(NS + "deleteById", id);
        }
    }

    @Override
    public List<StudyPlan> findByUserId(Long userId) {
        // 单参数直接传，SQL 中用 #{userId} 取值
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByUserId", userId);
        }
    }

    @Override
    public List<StudyPlan> findByUserIdAndStatus(Long userId, Integer status) {
        // 两个参数用 Map 传递，key 与 SQL 中的 #{userId} / #{status} 对应
        Map<String, Object> params = new HashMap<>();
        params.put("userId", userId);
        params.put("status", status);
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByUserIdAndStatus", params);
        }
    }
}
