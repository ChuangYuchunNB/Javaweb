package com.example.dao.impl;

import com.example.base.MyBatisUtil;
import com.example.dao.CourseDao;
import com.example.entity.Course;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

/**
 * 课程 Dao 实现类：基于 MyBatis 调用 CourseMapper.xml 中的 SQL。
 * 每个方法都"开 session -> 调 SQL -> 关 session"，简单直观。
 */
public class CourseDaoImpl implements CourseDao {

    /** Mapper 命名空间前缀，必须与 CourseMapper.xml 的 namespace 一致 */
    private static final String NS = "com.example.dao.CourseDao.";

    @Override
    public List<Course> findAll() {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findAll");
        }
    }

    @Override
    public Course findById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findById", id);
        }
    }

    @Override
    public int insert(Course course) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.insert(NS + "insert", course);
        }
    }

    @Override
    public int update(Course course) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.update(NS + "update", course);
        }
    }

    @Override
    public int deleteById(Long id) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.delete(NS + "deleteById", id);
        }
    }

    @Override
    public List<Course> findByStatus(Integer status) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByStatus", status);
        }
    }

    @Override
    public Course findByCourseCode(String courseCode) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectOne(NS + "findByCourseCode", courseCode);
        }
    }

    @Override
    public List<Course> findByCreateUserId(Long createUserId) {
        try (SqlSession session = MyBatisUtil.getSession()) {
            return session.selectList(NS + "findByCreateUserId", createUserId);
        }
    }
}
