package com.example.entity;

import java.util.Date;

// 知识点实体，对应表 t_knowledge_point
public class KnowledgePoint {
    private Long id;                // 知识点主键ID
    private Long courseId;          // 所属课程ID，关联 t_course.id
    private Long parentId;          // 父知识点ID，0表示根节点
    private String kpName;          // 知识点名称
    private String kpCode;          // 知识点编码
    private Integer difficulty;     // 难度 1~5
    private Integer sortNo;         // 同级排序号
    private String description;     // 说明
    private Integer status;         // 状态：0停用 1启用
    private Date createTime;        // 创建时间
    private Date updateTime;        // 更新时间

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public Long getParentId() { return parentId; }
    public void setParentId(Long parentId) { this.parentId = parentId; }

    public String getKpName() { return kpName; }
    public void setKpName(String kpName) { this.kpName = kpName; }

    public String getKpCode() { return kpCode; }
    public void setKpCode(String kpCode) { this.kpCode = kpCode; }

    public Integer getDifficulty() { return difficulty; }
    public void setDifficulty(Integer difficulty) { this.difficulty = difficulty; }

    public Integer getSortNo() { return sortNo; }
    public void setSortNo(Integer sortNo) { this.sortNo = sortNo; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }
}