package com.example.entity;

import java.util.Date;

// 角色实体，对应表 t_role

public class Role {
    private Long id;              // 角色主键ID
    private String roleCode;      // 角色编码：ADMIN/STUDENT
    private String roleName;      // 角色名称
    private String remark;        // 备注
    private Date createTime;      // 创建时间

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getRoleCode() { return roleCode; }
    public void setRoleCode(String roleCode) { this.roleCode = roleCode; }

    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }

    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }

    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}