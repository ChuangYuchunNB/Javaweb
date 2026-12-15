package com.example.service;

import com.example.base.BaseDao;
import com.example.entity.StudyTask;

import java.util.List;

/**
 * 学习任务业务接口。
 * 继承 BaseDao<StudyTask> 拥有通用 CRUD，额外增加按计划查任务、今日待办、完成任务等能力。
 */
public interface StudyTaskService extends BaseDao<StudyTask> {

    /**
     * 查询某个学习计划下的全部任务（计划详情页展开任务用）
     *
     * @param planId 学习计划ID
     * @return 任务列表，没有数据时返回空集合
     */
    List<StudyTask> findByPlanId(Long planId);

    /**
     * 查询某个用户某一天的任务，即首页的"今日待办"
     *
     * @param userId   用户ID
     * @param planDate 计划执行日期，只比较年月日
     * @return 任务列表，没有数据时返回空集合
     */
    List<StudyTask> findByUserIdAndPlanDate(Long userId, java.util.Date planDate);

    /**
     * 统计某个用户某一天指定状态的任务数，用于算今日完成进度
     *
     * @param userId   用户ID
     * @param planDate 计划执行日期，只比较年月日
     * @param status   任务状态：0未完成 1已完成
     * @return 符合条件的任务条数
     */
    int countByUserIdAndPlanDate(Long userId, java.util.Date planDate, Integer status);

    /**
     * 完成任务：把任务状态改为已完成并记录完成时间
     *
     * @param id 任务主键ID
     * @return 受影响行数
     */
    int finish(Long id);
}
