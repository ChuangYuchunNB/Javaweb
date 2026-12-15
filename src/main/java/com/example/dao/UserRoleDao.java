package com.example.dao;

import com.example.base.BaseDao;
import com.example.entity.UserRole;

import java.util.List;

/**
 * 用户-角色关联 Dao 接口。
 * 通用 CRUD 来自 BaseDao；按用户查关联、按用户清空关联等特有操作在这里额外声明。
 */
public interface UserRoleDao extends BaseDao<UserRole> {

    /**
     * 查询某个用户的全部角色关联记录
     *
     * @param userId 用户ID，对应 t_user_role.user_id
     * @return 关联记录列表，没有数据时返回空集合
     */
    List<UserRole> findByUserId(Long userId);

    /**
     * 删除某个用户的全部角色关联（重新分配角色前先清空）
     *
     * @param userId 用户ID，对应 t_user_role.user_id
     * @return 受影响行数
     */
    int deleteByUserId(Long userId);
}
