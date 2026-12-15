package com.example.service.impl;

import com.example.dao.CourseDao;
import com.example.dao.impl.CourseDaoImpl;
import com.example.entity.Course;
import com.example.service.CourseService;

import java.util.List;

/**
 * 课程业务实现类。
 * 本示例业务很简单，基本是"透传"给 Dao，保持分层清晰即可。
 */
public class CourseServiceImpl implements CourseService {

    /** 直接 new Dao 实现，示例工程不引入依赖注入 */
    private final CourseDao courseDao = new CourseDaoImpl();

    @Override
    public List<Course> findAll() {
        return courseDao.findAll();
    }

    @Override
    public Course findById(Long id) {
        return courseDao.findById(id);
    }

    @Override
    public int insert(Course course) {
        return courseDao.insert(course);
    }

    @Override
    public int update(Course course) {
        return courseDao.update(course);
    }

    @Override
    public int deleteById(Long id) {
        return courseDao.deleteById(id);
    }

    @Override
    public List<Course> findByStatus(Integer status) {
        return courseDao.findByStatus(status);
    }

    @Override
    public Course findByCourseCode(String courseCode) {
        return courseDao.findByCourseCode(courseCode);
    }

    @Override
    public List<Course> findByCreateUserId(Long createUserId) {
        return courseDao.findByCreateUserId(createUserId);
    }
}
