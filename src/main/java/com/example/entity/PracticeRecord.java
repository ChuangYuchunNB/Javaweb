package com.example.entity;

import java.util.Date;

// 答题记录实体，对应表 t_practice_record
public class PracticeRecord {
    private Long id;                // 答题记录主键ID
    private Long userId;            // 答题用户ID，关联 t_user.id
    private Long questionId;        // 题目ID，关联 t_question.id
    private Long courseId;          // 课程ID（冗余）
    private Long kpId;              // 知识点ID（冗余）
    private String userAnswer;      // 用户作答
    private Integer isCorrect;      // 是否正确：0错误 1正确 2未判
    private Integer costSeconds;    // 耗时（秒）
    private Integer source;         // 来源：1普通练习 2错题重做 3推荐
    private Date practiceTime;      // 答题时间

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }

    public Long getCourseId() { return courseId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }

    public Long getKpId() { return kpId; }
    public void setKpId(Long kpId) { this.kpId = kpId; }

    public String getUserAnswer() { return userAnswer; }
    public void setUserAnswer(String userAnswer) { this.userAnswer = userAnswer; }

    public Integer getIsCorrect() { return isCorrect; }
    public void setIsCorrect(Integer isCorrect) { this.isCorrect = isCorrect; }

    public Integer getCostSeconds() { return costSeconds; }
    public void setCostSeconds(Integer costSeconds) { this.costSeconds = costSeconds; }

    public Integer getSource() { return source; }
    public void setSource(Integer source) { this.source = source; }

    public Date getPracticeTime() { return practiceTime; }
    public void setPracticeTime(Date practiceTime) { this.practiceTime = practiceTime; }
}