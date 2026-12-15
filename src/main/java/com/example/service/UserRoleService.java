package com.example.service;

import com.example.base.BaseDao;
import com.example.entity.UserRole;

import java.util.List;

/**
 * 用户-角色关联业务接口。
 * 继承 BaseDao<UserRole> 拥有通用 CRUD，额外增加按用户查关联、按用户清空关联的能力。
 */
public interface UserRoleService extends BaseDao<UserRole> {

    /**
     * 查询某个用户的全部角色关联记录（页面回显用户角色时用）
     *
     * @param userId 用户ID
     * @return 关联记录列表，没有数据时返回空集合
     */
    List<UserRole> findByUserId(Long userId);

    /**
     * 删除某个用户的全部角色关联，重新分配角色前先调用它清空
     *
     * @param userId 用户ID
     * @return 受影响行数
     */
    int deleteByUserId(Long userId);
}
