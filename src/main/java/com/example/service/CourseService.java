package com.example.service;

import com.example.base.BaseDao;
import com.example.entity.Course;

import java.util.List;

/**
 * 课程业务接口。
 * 继承 BaseDao<Course> 拥有通用 CRUD，额外提供按状态、按编码、按创建人检索课程的能力。
 */
public interface CourseService extends BaseDao<Course> {

    /**
     * 查询某个状态下的课程列表，供课程管理页按"启用 / 停用"过滤展示
     *
     * @param status 1 启用、0 停用
     */
    List<Course> findByStatus(Integer status);

    /**
     * 按课程编码取课程，用于新增或修改时判断编码是否已被占用
     *
     * @param courseCode 课程编码
     * @return 未占用返回 null
     */
    Course findByCourseCode(String courseCode);

    /**
     * 查询某位教师（创建人）负责的课程，用于"我的课程"列表
     *
     * @param createUserId 创建人主键
     */
    List<Course> findByCreateUserId(Long createUserId);
}
