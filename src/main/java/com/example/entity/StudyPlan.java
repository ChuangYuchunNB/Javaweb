package com.example.entity;

import java.util.Date;

// 学习计划实体，对应表 t_study_plan
public class StudyPlan {
    private Long id;                // 计划主键ID
    private Long userId;            // 用户ID，关联 t_user.id
    private Long courseId;          // 课程ID，关联 t_course.id
    private String planTitle;       // 计划标题
    private Date startDate;         // 开始日期
    private Date endDate;           // 结束日期
    private String targetDesc;      // 目标描述
    private Integer status;         // 状态：0进行中 1已完成 2已取消
    private Date createTime;        // 创建时间
    private Date updateTime;        // 更新时间

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public String getPlanTitle() { return planTitle; }
    public void setPlanTitle(String planTitle) { this.planTitle = planTitle; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public String getTargetDesc() { return targetDesc; }
    public void setTargetDesc(String targetDesc) { this.targetDesc = targetDesc; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }
}