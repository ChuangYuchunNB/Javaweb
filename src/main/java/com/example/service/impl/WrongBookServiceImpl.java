package com.example.service.impl;

import com.example.dao.WrongBookDao;
import com.example.dao.impl.WrongBookDaoImpl;
import com.example.entity.WrongBook;
import com.example.service.WrongBookService;

import java.util.List;

/**
 * 错题本业务实现类。
 * 本示例业务很简单，基本是"透传"给 Dao，保持分层清晰即可。
 */
public class WrongBookServiceImpl implements WrongBookService {

    /** 直接 new Dao 实现，示例工程不引入依赖注入 */
    private final WrongBookDao wrongBookDao = new WrongBookDaoImpl();

    @Override
    public List<WrongBook> findAll() {
        return wrongBookDao.findAll();
    }

    @Override
    public WrongBook findById(Long id) {
        return wrongBookDao.findById(id);
    }

    @Override
    public int insert(WrongBook wrongBook) {
        return wrongBookDao.insert(wrongBook);
    }

    @Override
    public int update(WrongBook wrongBook) {
        return wrongBookDao.update(wrongBook);
    }

    @Override
    public int deleteById(Long id) {
        return wrongBookDao.deleteById(id);
    }

    @Override
    public List<WrongBook> findByUserId(Long userId) {
        return wrongBookDao.findByUserId(userId);
    }

    @Override
    public WrongBook findByUserIdAndQuestionId(Long userId, Long questionId) {
        return wrongBookDao.findByUserIdAndQuestionId(userId, questionId);
    }

    @Override
    public int countByUserId(Long userId) {
        return wrongBookDao.countByUserId(userId);
    }
}
