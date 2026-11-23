package com.example.service.impl;

import com.example.dao.UserDao;
import com.example.dao.impl.UserDaoImpl;
import com.example.entity.User;
import com.example.service.UserService;

import java.util.List;

/**
 * 用户业务实现类。
 * 本示例业务很简单，基本是"透传"给 Dao，保持分层清晰即可。
 */
public class UserServiceImpl implements UserService {

    /** 直接 new Dao 实现，示例工程不引入依赖注入 */
    private final UserDao userDao = new UserDaoImpl();

    @Override
    public List<User> findAll() {
        return userDao.findAll();
    }

    @Override
    public User findById(Integer id) {
        return userDao.findById(id);
    }

    @Override
    public int insert(User user) {
        return userDao.insert(user);
    }

    @Override
    public int update(User user) {
        return userDao.update(user);
    }

    @Override
    public int deleteById(Integer id) {
        return userDao.deleteById(id);
    }

    @Override
    public User login(String username, String password) {
        // 简单判空，避免 null 拼进 SQL 参数
        if (username == null || password == null) {
            return null;
        }
        return userDao.findByUsernameAndPassword(username, password);
    }
}