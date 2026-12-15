package com.example.entity;

import java.util.Date;

// 学习任务实体，对应表 t_study_task
public class StudyTask {
    private Long id;                // 任务主键ID
    private Long planId;            // 所属计划ID，关联 t_study_plan.id
    private Long userId;            // 用户ID，关联 t_user.id
    private Long kpId;              // 关联知识点ID，可为空
    private String taskTitle;       // 任务标题
    private Date planDate;          // 计划执行日期
    private Integer status;         // 状态：0未完成 1已完成
    private Date finishTime;        // 完成时间
    private String remark;          // 备注

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPlanId() { return planId; }
    public void setPlanId(Long planId) { this.planId = planId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getKpId() { return kpId; }
    public void setKpId(Long kpId) { this.kpId = kpId; }

    public String getTaskTitle() { return taskTitle; }
    public void setTaskTitle(String taskTitle) { this.taskTitle = taskTitle; }

    public Date getPlanDate() { return planDate; }
    public void setPlanDate(Date planDate) { this.planDate = planDate; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Date getFinishTime() { return finishTime; }
    public void setFinishTime(Date finishTime) { this.finishTime = finishTime; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
}