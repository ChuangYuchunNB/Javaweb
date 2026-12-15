package com.example.service;

import com.example.base.BaseDao;
import com.example.entity.StudyPlan;
import com.example.entity.StudyTask;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 学习计划业务接口（阶段 7 扩展为"计划 + 任务"门面）。
 *
 * 表与状态约定（以阶段 1 建表为准，与提示词里的单表假设不同）：
 *   t_study_plan  计划：user_id、plan_title、start_date/end_date、status（0进行中 1已完成 2已取消）
 *   t_study_task  任务：plan_id、user_id、kp_id、task_title、plan_date、status（0未完成 1已完成）、finish_time
 * 提示词中的"新增计划（选知识点 + 日期）"对应本库的<b>任务</b>；
 * 由于 t_study_task.plan_id 非空且有外键，系统会为每个学生自动维护一个默认计划来承载任务。
 */
public interface StudyPlanService extends BaseDao<StudyPlan> {

    /**
     * 查询某个用户的全部学习计划（计划列表页），按创建时间倒序
     *
     * @param userId 用户ID
     * @return 计划列表，没有数据时返回空集合
     */
    List<StudyPlan> findByUserId(Long userId);

    /**
     * 查询某个用户的指定状态计划，例如只看"进行中"的计划
     *
     * @param userId 用户ID
     * @param status 计划状态：0进行中 1已完成 2已取消
     * @return 计划列表，没有数据时返回空集合
     */
    List<StudyPlan> findByUserIdAndStatus(Long userId, Integer status);

    /**
     * 学生端任务列表（可按状态筛选：全部 / 未完成 / 已完成），联表带出知识点与课程名。
     *
     * @param userId 学生用户ID
     * @param status 0未完成 1已完成，null 表示全部
     */
    List<Map<String, Object>> taskList(Long userId, Integer status);

    /**
     * 新增一条学习任务：选知识点 + 日期 + 标题（可选备注）。
     * 标题为空时自动用"学习《知识点名》"，任务挂到该学生的默认计划下。
     *
     * @param userId   学生用户ID
     * @param kpId     知识点ID（必填，Service 校验）
     * @param taskTitle 任务标题，可空
     * @param planDate 计划执行日期（必填，Service 校验）
     * @param remark   备注，可空
     * @throws IllegalArgumentException 知识点或日期为空时抛出，由 Controller 转成页面提示
     */
    void addTask(Long userId, Long kpId, String taskTitle, LocalDate planDate, String remark);

    /**
     * 标记任务完成（status = 1，finish_time = 当前时间）。只允许操作自己的任务。
     *
     * @return true 表示操作成功；任务不存在或不属于该用户返回 false
     */
    boolean finishTask(Long taskId, Long userId);

    /**
     * 删除任务。只允许删除自己的任务。
     *
     * @return true 表示删除成功；任务不存在或不属于该用户返回 false
     */
    boolean deleteTask(Long taskId, Long userId);

    /**
     * 今日待完成任务数（首页"今日待办"数字）。"今日"用 java.time.LocalDate 判定。
     */
    int todayTodoCount(Long userId);

    /**
     * 今日全部任务（含已完成），供首页列出标题。
     */
    List<StudyTask> todayTasks(Long userId);

    /**
     * 教师端：查看自己所教课程下学生的任务完成情况（简单列表）。
     */
    List<Map<String, Object>> teacherTaskList(Long teacherId);

    /**
     * 取该用户的默认计划：已有计划就用第一个，没有则自动创建"我的学习计划"。
     *
     * @return 计划主键（新建计划由 MyBatis 回填自增 id）
     */
    Long ensureDefaultPlan(Long userId);
}
