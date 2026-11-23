package com.example.dao;

import com.example.base.BaseDao;
import com.example.entity.User;

/**
 * 用户 Dao 接口。
 * 通用 CRUD 来自 BaseDao；用户特有的操作（如登录查询）在这里额外声明。
 */
public interface UserDao extends BaseDao<User> {

    /**
     * 按用户名 + 密码查询用户（登录用）
     *
     * @return 查到返回 User，查不到返回 null
     */
    User findByUsernameAndPassword(String username, String password);
}