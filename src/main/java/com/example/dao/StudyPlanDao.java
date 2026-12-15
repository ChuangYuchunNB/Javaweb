package com.example.dao;

import com.example.base.BaseDao;
import com.example.entity.StudyPlan;

import java.util.List;

/**
 * 学习计划 Dao 接口。
 * 通用 CRUD 来自 BaseDao；按用户、按状态查询计划等特有操作在这里额外声明。
 */
public interface StudyPlanDao extends BaseDao<StudyPlan> {

    /**
     * 查询某个用户的全部学习计划，按创建时间倒序（最新的在最前）
     *
     * @param userId 用户ID，对应 t_study_plan.user_id
     * @return 计划列表，没有数据时返回空集合
     */
    List<StudyPlan> findByUserId(Long userId);

    /**
     * 查询某个用户指定状态的学习计划，按创建时间倒序
     *
     * @param userId 用户ID，对应 t_study_plan.user_id
     * @param status 计划状态：0进行中 1已完成 2已取消
     * @return 计划列表，没有数据时返回空集合
     */
    List<StudyPlan> findByUserIdAndStatus(Long userId, Integer status);
}
