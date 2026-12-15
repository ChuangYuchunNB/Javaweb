package com.example.service.impl;

import com.example.dao.StudyTaskDao;
import com.example.dao.impl.StudyTaskDaoImpl;
import com.example.entity.StudyTask;
import com.example.service.StudyTaskService;

import java.util.List;

/**
 * 学习任务业务实现类。
 * 本阶段业务很简单，基本是"透传"给 Dao，保持分层清晰即可。
 */
public class StudyTaskServiceImpl implements StudyTaskService {

    /** 直接 new Dao 实现，示例工程不引入依赖注入 */
    private final StudyTaskDao studyTaskDao = new StudyTaskDaoImpl();

    @Override
    public List<StudyTask> findAll() {
        return studyTaskDao.findAll();
    }

    @Override
    public StudyTask findById(Long id) {
        return studyTaskDao.findById(id);
    }

    @Override
    public int insert(StudyTask studyTask) {
        return studyTaskDao.insert(studyTask);
    }

    @Override
    public int update(StudyTask studyTask) {
        return studyTaskDao.update(studyTask);
    }

    @Override
    public int deleteById(Long id) {
        return studyTaskDao.deleteById(id);
    }

    @Override
    public List<StudyTask> findByPlanId(Long planId) {
        return studyTaskDao.findByPlanId(planId);
    }

    @Override
    public List<StudyTask> findByUserIdAndPlanDate(Long userId, java.util.Date planDate) {
        return studyTaskDao.findByUserIdAndPlanDate(userId, planDate);
    }

    @Override
    public int countByUserIdAndPlanDate(Long userId, java.util.Date planDate, Integer status) {
        return studyTaskDao.countByUserIdAndPlanDate(userId, planDate, status);
    }

    @Override
    public int finish(Long id) {
        return studyTaskDao.finish(id);
    }
}
