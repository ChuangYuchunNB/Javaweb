package com.example.entity;

import java.util.Date;

// 用户-角色关联实体，对应表 t_user_role
public class UserRole {
    private Long id;            // 主键ID
    private Long userId;        // 用户ID，关联 t_user.id
    private Long roleId;        // 角色ID，关联 t_role.id
    private Date createTime;    // 创建时间

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Long getRoleId() { return roleId; }
    public void setRoleId(Long roleId) { this.roleId = roleId; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}