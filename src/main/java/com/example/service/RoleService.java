package com.example.service;

import com.example.base.BaseDao;
import com.example.entity.Role;

import java.util.List;

/**
 * 角色业务接口。
 * 继承 BaseDao<Role> 拥有通用 CRUD，额外增加按编码查角色、查用户角色等能力。
 */
public interface RoleService extends BaseDao<Role> {

    /**
     * 按角色编码查询角色，例如登录后判断是不是管理员
     *
     * @param roleCode 角色编码，如 ADMIN / STUDENT / TEACHER
     * @return 查到返回 Role，查不到返回 null
     */
    Role findByRoleCode(String roleCode);

    /**
     * 查询某个用户拥有的全部角色，用于组装用户权限
     *
     * @param userId 用户ID
     * @return 角色列表，没有数据时返回空集合
     */
    List<Role> findByUserId(Long userId);
}
