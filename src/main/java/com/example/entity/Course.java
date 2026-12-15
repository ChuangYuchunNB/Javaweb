package com.example.entity;

import java.util.Date;


// 课程实体，对应表 t_course
public class Course {
    private Long id;                // 课程主键ID
    private String courseCode;      // 课程编码
    private String courseName;      // 课程名称
    private String description;     // 课程简介
    private Integer status;         // 状态：0停用 1启用
    private Long createUserId;      // 创建人ID，关联 t_user.id
    private Date createTime;        // 创建时间
    private Date updateTime;        // 更新时间

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Long getCreateUserId() { return createUserId; }
    public void setCreateUserId(Long createUserId) { this.createUserId = createUserId; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }
}