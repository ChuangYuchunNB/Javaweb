package com.example.dao.impl;

import com.example.base.MyBatisUtil;
import com.example.dao.StudyTaskDao;
import com.example.entity.StudyTask;
import org.apache.ibatis.session.SqlSession;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学习任务 Dao 实现类：基于 MyBatis 调用 StudyTaskMapper.xml 中的 SQL。
 * 每个方法都"开 session -> 调 SQL -> 关 session"，简单直观。
 */
public class StudyTaskDaoImpl implements StudyTaskDao {

    /** Mapper 命名空间前缀，必须与 StudyTaskMapper.xml 的 namespace 一致 */
    private static final String NS = "com.example.dao.StudyTaskDao.";

    @Override
    public List<StudyTask> findAll() {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findAll");
        }
    }

    @Override
    public StudyTask findById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findById", id);
        }
    }

    @Override
    public int insert(StudyTask studyTask) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.insert(NS + "insert", studyTask);
        }
    }

    @Override
    public int update(StudyTask studyTask) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.update(NS + "update", studyTask);
        }
    }

    @Override
    public int deleteById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.delete(NS + "deleteById", id);
        }
    }

    @Override
    public List<StudyTask> findByPlanId(Long planId) {
        // 单参数直接传，SQL 中用 #{planId} 取值
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByPlanId", planId);
        }
    }

    @Override
    public List<StudyTask> findByUserIdAndPlanDate(Long userId, java.util.Date planDate) {
        // 两个参数用 Map 传递，key 与 SQL 中的 #{userId} / #{planDate} 对应
        Map<String, Object> params = new HashMap<>();
        params.put("userId", userId);
        params.put("planDate", planDate);
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByUserIdAndPlanDate", params);
        }
    }

    @Override
    public int countByUserIdAndPlanDate(Long userId, java.util.Date planDate, Integer status) {
        // 三个参数用 Map 传递，key 与 SQL 中的 #{userId} / #{planDate} / #{status} 对应
        Map<String, Object> params = new HashMap<>();
        params.put("userId", userId);
        params.put("planDate", planDate);
        params.put("status", status);
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "countByUserIdAndPlanDate", params);
        }
    }

    @Override
    public int finish(Long id) {
        // 单参数直接传，SQL 中用 #{id} 取值
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.update(NS + "finish", id);
        }
    }

    @Override
    public List<Map<String, Object>> findDetailByUserId(Long userId, Integer status) {
        // status 为 null 时 XML 里的 <if> 不拼接状态条件，即查询全部状态
        Map<String, Object> params = new HashMap<>();
        params.put("userId", userId);
        params.put("status", status);
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findDetailByUserId", params);
        }
    }

    @Override
    public List<Map<String, Object>> findDetailByTeacherId(Long teacherId) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findDetailByTeacherId", teacherId);
        }
    }
}
