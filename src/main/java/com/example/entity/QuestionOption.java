package com.example.entity;


// 题目选项实体，对应表 t_question_option
public class QuestionOption {
    private Long id;                // 选项主键ID
    private Long questionId;        // 题目ID，关联 t_question.id
    private String optionLabel;     // 选项标号 A/B/C/D
    private String optionContent;   // 选项内容
    private Integer isCorrect;      // 是否正确选项：0否 1是
    private Integer sortNo;         // 排序号

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getQuestionId() { return questionId; }
    public void setQuestionId(Long questionId) { this.questionId = questionId; }

    public String getOptionLabel() { return optionLabel; }
    public void setOptionLabel(String optionLabel) { this.optionLabel = optionLabel; }

    public String getOptionContent() { return optionContent; }
    public void setOptionContent(String optionContent) { this.optionContent = optionContent; }

    public Integer getIsCorrect() { return isCorrect; }
    public void setIsCorrect(Integer isCorrect) { this.isCorrect = isCorrect; }

    public Integer getSortNo() { return sortNo; }
    public void setSortNo(Integer sortNo) { this.sortNo = sortNo; }
}