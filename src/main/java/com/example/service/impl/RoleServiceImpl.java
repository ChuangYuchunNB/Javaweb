package com.example.service.impl;

import com.example.dao.RoleDao;
import com.example.dao.impl.RoleDaoImpl;
import com.example.entity.Role;
import com.example.service.RoleService;

import java.util.List;

/**
 * 角色业务实现类。
 * 本阶段业务很简单，基本是"透传"给 Dao，保持分层清晰即可。
 */
public class RoleServiceImpl implements RoleService {

    /** 直接 new Dao 实现，示例工程不引入依赖注入 */
    private final RoleDao roleDao = new RoleDaoImpl();

    @Override
    public List<Role> findAll() {
        return roleDao.findAll();
    }

    @Override
    public Role findById(Long id) {
        return roleDao.findById(id);
    }

    @Override
    public int insert(Role role) {
        return roleDao.insert(role);
    }

    @Override
    public int update(Role role) {
        return roleDao.update(role);
    }

    @Override
    public int deleteById(Long id) {
        return roleDao.deleteById(id);
    }

    @Override
    public Role findByRoleCode(String roleCode) {
        return roleDao.findByRoleCode(roleCode);
    }

    @Override
    public List<Role> findByUserId(Long userId) {
        return roleDao.findByUserId(userId);
    }
}
