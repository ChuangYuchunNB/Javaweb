package com.example.dao.impl;

import com.example.base.MyBatisUtil;
import com.example.dao.PracticeRecordDao;
import com.example.entity.PracticeRecord;
import org.apache.ibatis.session.SqlSession;

import java.util.List;
import java.util.Map;

/**
 * 答题记录 Dao 实现类：基于 MyBatis 调用 PracticeRecordMapper.xml 中的 SQL。
 * 每个方法都"开 session -> 调 SQL -> 关 session"，简单直观。
 */
public class PracticeRecordDaoImpl implements PracticeRecordDao {

    /** Mapper 命名空间前缀，必须与 PracticeRecordMapper.xml 的 namespace 一致 */
    private static final String NS = "com.example.dao.PracticeRecordDao.";

    @Override
    public List<PracticeRecord> findAll() {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findAll");
        }
    }

    @Override
    public PracticeRecord findById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findById", id);
        }
    }

    @Override
    public int insert(PracticeRecord practiceRecord) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.insert(NS + "insert", practiceRecord);
        }
    }

    @Override
    public int update(PracticeRecord practiceRecord) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.update(NS + "update", practiceRecord);
        }
    }

    @Override
    public int deleteById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.delete(NS + "deleteById", id);
        }
    }

    @Override
    public List<PracticeRecord> findByUserId(Long userId) {
        // 单参数直接传递，SQL 中用 #{userId} 取值
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByUserId", userId);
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

    @Override
    public int countCorrectByUserId(Long userId) {
        // COUNT 查询只返回一个数字，注意拆箱前判 null
        try (SqlSession session = MyBatisUtil.getSession()) {
            Integer count = session.selectOne(NS + "countCorrectByUserId", userId);
            return count == null ? 0 : count;
        }
    }

    @Override
    public List<Map<String, Object>> findWrongSummaryByUserId(Long userId) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findWrongSummaryByUserId", userId);
        }
    }

    @Override
    public Map<String, Object> statOverviewByUserId(Long userId) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "statOverviewByUserId", userId);
        }
    }

    @Override
    public List<Map<String, Object>> statByKp(Long userId) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "statByKp", userId);
        }
    }

    @Override
    public List<Map<String, Object>> statLast7Days(Long userId) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "statLast7Days", userId);
        }
    }

    @Override
    public Map<String, Object> statLastPracticeDay(Long userId) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "statLastPracticeDay", userId);
        }
    }
}
