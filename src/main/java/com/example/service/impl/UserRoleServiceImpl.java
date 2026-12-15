package com.example.service.impl;

import com.example.dao.UserRoleDao;
import com.example.dao.impl.UserRoleDaoImpl;
import com.example.entity.UserRole;
import com.example.service.UserRoleService;

import java.util.List;

/**
 * 用户-角色关联业务实现类。
 * 本阶段业务很简单，基本是"透传"给 Dao，保持分层清晰即可。
 */
public class UserRoleServiceImpl implements UserRoleService {

    /** 直接 new Dao 实现，示例工程不引入依赖注入 */
    private final UserRoleDao userRoleDao = new UserRoleDaoImpl();

    @Override
    public List<UserRole> findAll() {
        return userRoleDao.findAll();
    }

    @Override
    public UserRole findById(Long id) {
        return userRoleDao.findById(id);
    }

    @Override
    public int insert(UserRole userRole) {
        return userRoleDao.insert(userRole);
    }

    @Override
    public int update(UserRole userRole) {
        return userRoleDao.update(userRole);
    }

    @Override
    public int deleteById(Long id) {
        return userRoleDao.deleteById(id);
    }

    @Override
    public List<UserRole> findByUserId(Long userId) {
        return userRoleDao.findByUserId(userId);
    }

    @Override
    public int deleteByUserId(Long userId) {
        return userRoleDao.deleteByUserId(userId);
    }
}
