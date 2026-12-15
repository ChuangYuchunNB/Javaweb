package com.example.entity;

import java.util.Date;

// * 题目实体，对应表 t_question
public class Question {
    private Long id;                // 题目主键ID
    private Long courseId;          // 所属课程ID，关联 t_course.id
    private Long kpId;              // 所属知识点ID，关联 t_knowledge_point.id
    private Integer questionType;   // 题型：1单选 2多选 3判断 4简答
    private String stem;            // 题干
    private String answer;          // 标准答案
    private String analysis;        // 解析
    private Integer difficulty;     // 难度 1~5
    private Integer score;          // 分值
    private Integer status;         // 状态：0下架 1上架
    private Long createUserId;      // 创建人ID，关联 t_user.id
    private Date createTime;        // 创建时间
    private Date updateTime;        // 更新时间

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public Long getKpId() { return kpId; }
    public void setKpId(Long kpId) { this.kpId = kpId; }

    public Integer getQuestionType() { return questionType; }
    public void setQuestionType(Integer questionType) { this.questionType = questionType; }

    public String getStem() { return stem; }
    public void setStem(String stem) { this.stem = stem; }

    public String getAnswer() { return answer; }
    public void setAnswer(String answer) { this.answer = answer; }

    public String getAnalysis() { return analysis; }
    public void setAnalysis(String analysis) { this.analysis = analysis; }

    public Integer getDifficulty() { return difficulty; }
    public void setDifficulty(Integer difficulty) { this.difficulty = difficulty; }

    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Long getCreateUserId() { return createUserId; }
    public void setCreateUserId(Long createUserId) { this.createUserId = createUserId; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }
}