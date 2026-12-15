package com.example.service.impl;

import com.example.dao.KnowledgePointDao;
import com.example.dao.impl.KnowledgePointDaoImpl;
import com.example.entity.KnowledgePoint;
import com.example.service.KnowledgePointService;

import java.util.List;

/**
 * 知识点业务实现类。
 * 本示例业务很简单，基本是"透传"给 Dao，保持分层清晰即可。
 */
public class KnowledgePointServiceImpl implements KnowledgePointService {

    /** 直接 new Dao 实现，示例工程不引入依赖注入 */
    private final KnowledgePointDao knowledgePointDao = new KnowledgePointDaoImpl();

    @Override
    public List<KnowledgePoint> findAll() {
        return knowledgePointDao.findAll();
    }

    @Override
    public KnowledgePoint findById(Long id) {
        return knowledgePointDao.findById(id);
    }

    @Override
    public int insert(KnowledgePoint knowledgePoint) {
        return knowledgePointDao.insert(knowledgePoint);
    }

    @Override
    public int update(KnowledgePoint knowledgePoint) {
        return knowledgePointDao.update(knowledgePoint);
    }

    @Override
    public int deleteById(Long id) {
        return knowledgePointDao.deleteById(id);
    }

    @Override
    public List<KnowledgePoint> findByCourseId(Long courseId) {
        return knowledgePointDao.findByCourseId(courseId);
    }

    @Override
    public List<KnowledgePoint> findByParentId(Long parentId) {
        return knowledgePointDao.findByParentId(parentId);
    }

    @Override
    public int countByCourseId(Long courseId) {
        return knowledgePointDao.countByCourseId(courseId);
    }
}
