package com.example.service;

import com.example.base.BaseDao;
import com.example.entity.User;

/**
 * 用户业务接口。
 * 继承 BaseDao<User> 拥有通用 CRUD，额外增加 login 登录校验。
 */
public interface UserService extends BaseDao<User> {

    /**
     * 登录校验：用户名 + 密码正确返回用户对象，否则返回 null
     */
    User login(String username, String password);
}