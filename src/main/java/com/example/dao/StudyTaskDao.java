package com.example.dao;

import com.example.base.BaseDao;
import com.example.entity.StudyTask;

import java.util.List;
import java.util.Map;

/**
 * 学习任务 Dao 接口。
 * 通用 CRUD 来自 BaseDao；按计划查任务、按日期查今日待办等特有操作在这里额外声明。
 */
public interface StudyTaskDao extends BaseDao<StudyTask> {

    /**
     * 查询某个学习计划下的全部任务，按计划日期、主键排序
     *
     * @param planId 学习计划ID，对应 t_study_task.plan_id
     * @return 任务列表，没有数据时返回空集合
     */
    List<StudyTask> findByPlanId(Long planId);

    /**
     * 查询某个用户在指定某一天的任务（首页"今日待办"用）
     *
     * @param userId   用户ID，对应 t_study_task.user_id
     * @param planDate 计划执行日期，只比较年月日
     * @return 任务列表，没有数据时返回空集合
     */
    List<StudyTask> findByUserIdAndPlanDate(Long userId, java.util.Date planDate);

    /**
     * 统计某个用户在指定某一天、指定状态的任务数量
     *
     * @param userId   用户ID，对应 t_study_task.user_id
     * @param planDate 计划执行日期，只比较年月日
     * @param status   任务状态：0未完成 1已完成
     * @return 符合条件的任务条数
     */
    int countByUserIdAndPlanDate(Long userId, java.util.Date planDate, Integer status);

    /**
     * 把任务标记为已完成：status 置 1，finish_time 取当前时间
     *
     * @param id 任务主键ID
     * @return 受影响行数
     */
    int finish(Long id);

    /**
     * 学生端任务列表：联表带出知识点名、课程名，支持按状态筛选。
     * 日期列已格式化为字符串，可直接在 JSP 显示。
     *
     * @param userId 用户ID
     * @param status 任务状态：0未完成 1已完成；传 null 表示全部
     * @return 每行 Map：id / taskTitle / planDate / status / finishTime / remark / kpId / kpName / courseName
     */
    List<Map<String, Object>> findDetailByUserId(Long userId, Integer status);

    /**
     * 教师端：查看自己所教课程下学生的学习任务完成情况。
     *
     * @param teacherId 教师用户ID，匹配 t_course.create_user_id
     * @return 每行 Map：id / studentName / taskTitle / kpName / courseName / planDate / status / finishTime
     */
    List<Map<String, Object>> findDetailByTeacherId(Long teacherId);
}
