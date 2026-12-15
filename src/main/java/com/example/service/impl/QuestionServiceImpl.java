package com.example.service.impl;

import com.example.dao.QuestionDao;
import com.example.dao.impl.QuestionDaoImpl;
import com.example.entity.Question;
import com.example.service.QuestionService;

import java.util.List;

/**
 * 题目业务实现类。
 * 本示例业务很简单，基本是"透传"给 Dao，保持分层清晰即可。
 */
public class QuestionServiceImpl implements QuestionService {

    /** 直接 new Dao 实现，示例工程不引入依赖注入 */
    private final QuestionDao questionDao = new QuestionDaoImpl();

    @Override
    public List<Question> findAll() {
        return questionDao.findAll();
    }

    @Override
    public Question findById(Long id) {
        return questionDao.findById(id);
    }

    @Override
    public int insert(Question question) {
        return questionDao.insert(question);
    }

    @Override
    public int update(Question question) {
        return questionDao.update(question);
    }

    @Override
    public int deleteById(Long id) {
        return questionDao.deleteById(id);
    }

    @Override
    public List<Question> findByKpId(Long kpId) {
        return questionDao.findByKpId(kpId);
    }

    @Override
    public List<Question> findByCourseId(Long courseId) {
        return questionDao.findByCourseId(courseId);
    }

    @Override
    public List<Question> findByKpIdAndDifficulty(Long kpId, Integer difficulty) {
        return questionDao.findByKpIdAndDifficulty(kpId, difficulty);
    }

    @Override
    public int countByKpId(Long kpId) {
        return questionDao.countByKpId(kpId);
    }
}
