package com.example.entity;

import java.util.Date;

// 错题本实体，对应表 t_wrong_book
public class WrongBook {
    private Long id;                    // 错题主键ID
    private Long userId;                // 用户ID，关联 t_user.id
    private Long questionId;            // 题目ID，关联 t_question.id
    private Long kpId;                  // 知识点ID（冗余）
    private Integer wrongCount;         // 累计答错次数
    private String lastUserAnswer;      // 最近一次错误答案
    private Date lastWrongTime;         // 最近一次答错时间
    private Integer status;             // 状态：0待复习 1已掌握
    private Date createTime;            // 创建时间
    private Date updateTime;            // 更新时间

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }

    public Long getKpId() { return kpId; }
    public void setKpId(Long kpId) { this.kpId = kpId; }

    public Integer getWrongCount() { return wrongCount; }
    public void setWrongCount(Integer wrongCount) { this.wrongCount = wrongCount; }

    public String getLastUserAnswer() { return lastUserAnswer; }
    public void setLastUserAnswer(String lastUserAnswer) { this.lastUserAnswer = lastUserAnswer; }

    public Date getLastWrongTime() { return lastWrongTime; }
    public void setLastWrongTime(Date lastWrongTime) { this.lastWrongTime = lastWrongTime; }

    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }

    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }
}