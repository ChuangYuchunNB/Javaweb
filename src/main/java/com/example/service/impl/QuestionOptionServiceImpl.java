package com.example.service.impl;

import com.example.dao.QuestionOptionDao;
import com.example.dao.impl.QuestionOptionDaoImpl;
import com.example.entity.QuestionOption;
import com.example.service.QuestionOptionService;

import java.util.List;

/**
 * 题目选项业务实现类。
 * 本示例业务很简单，基本是"透传"给 Dao，保持分层清晰即可。
 */
public class QuestionOptionServiceImpl implements QuestionOptionService {

    /** 直接 new Dao 实现，示例工程不引入依赖注入 */
    private final QuestionOptionDao questionOptionDao = new QuestionOptionDaoImpl();

    @Override
    public List<QuestionOption> findAll() {
        return questionOptionDao.findAll();
    }

    @Override
    public QuestionOption findById(Long id) {
        return questionOptionDao.findById(id);
    }

    @Override
    public int insert(QuestionOption questionOption) {
        return questionOptionDao.insert(questionOption);
    }

    @Override
    public int update(QuestionOption questionOption) {
        return questionOptionDao.update(questionOption);
    }

    @Override
    public int deleteById(Long id) {
        return questionOptionDao.deleteById(id);
    }

    @Override
    public List<QuestionOption> findByQuestionId(Long questionId) {
        return questionOptionDao.findByQuestionId(questionId);
    }

    @Override
    public int deleteByQuestionId(Long questionId) {
        return questionOptionDao.deleteByQuestionId(questionId);
    }
}
