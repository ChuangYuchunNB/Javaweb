package com.example.dao;

import com.example.base.BaseDao;
import com.example.entity.Role;

import java.util.List;

/**
 * 角色 Dao 接口。
 * 通用 CRUD 来自 BaseDao；按角色编码查、按用户查角色等特有操作在这里额外声明。
 */
public interface RoleDao extends BaseDao<Role> {

    /**
     * 按角色编码查询角色
     *
     * @param roleCode 角色编码，如 ADMIN / STUDENT / TEACHER，对应 t_role.role_code
     * @return 查到返回 Role，查不到返回 null
     */
    Role findByRoleCode(String roleCode);

    /**
     * 查询某个用户拥有的全部角色（t_role 关联 t_user_role）
     *
     * @param userId 用户ID，对应 t_user_role.user_id
     * @return 角色列表，没有数据时返回空集合
     */
    List<Role> findByUserId(Long userId);
}
