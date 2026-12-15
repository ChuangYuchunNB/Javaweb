package com.example.dao;

import com.example.base.BaseDao;
import com.example.entity.Course;

import java.util.List;

/**
 * 课程 Dao 接口。
 * 通用 CRUD 来自 BaseDao；课程特有的操作（按状态、按编码、按创建人查询）在这里额外声明。
 */
public interface CourseDao extends BaseDao<Course> {

    /**
     * 按状态查询课程
     *
     * @param status 课程状态：1 启用、0 停用
     * @return 符合条件的课程列表，没有则返回空集合
     */
    List<Course> findByStatus(Integer status);

    /**
     * 按课程编码查询课程（新增 / 修改前的唯一性校验用）
     *
     * @param courseCode 课程编码，库里要求唯一
     * @return 查到返回 Course，查不到返回 null
     */
    Course findByCourseCode(String courseCode);

    /**
     * 按创建人查询课程
     *
     * @param createUserId 创建人主键，对应 t_user.id
     * @return 该创建人录入的课程列表，没有则返回空集合
     */
    List<Course> findByCreateUserId(Long createUserId);
}
