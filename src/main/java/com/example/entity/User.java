package com.example.entity;

import java.util.Date;

/**
 * 用户实体类，对应数据库表 t_user。
 * 字段名与列名通过 MyBatis 的下划线转驼峰自动映射。
 */
public class User {

    /** 主键 */
    private Integer id;
    /** 用户名 */
    private String username;
    /** 密码（示例不做加密） */
    private String password;
    /** 真实姓名 */
    private String realName;
    /** 创建时间 */
    private Date createTime;

    public User() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRealName() {
        return realName;
    }

    public void setRealName(String realName) {
        this.realName = realName;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}