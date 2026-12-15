package com.example.service.impl;

import com.example.dao.PracticeRecordDao;
import com.example.dao.impl.PracticeRecordDaoImpl;
import com.example.entity.PracticeRecord;
import com.example.service.PracticeRecordService;

import java.util.List;

/**
 * 答题记录业务实现类。
 * 本示例业务很简单，基本是"透传"给 Dao，保持分层清晰即可。
 */
public class PracticeRecordServiceImpl implements PracticeRecordService {

    /** 直接 new Dao 实现，示例工程不引入依赖注入 */
    private final PracticeRecordDao practiceRecordDao = new PracticeRecordDaoImpl();

    @Override
    public List<PracticeRecord> findAll() {
        return practiceRecordDao.findAll();
    }

    @Override
    public PracticeRecord findById(Long id) {
        return practiceRecordDao.findById(id);
    }

    @Override
    public int insert(PracticeRecord practiceRecord) {
        return practiceRecordDao.insert(practiceRecord);
    }

    @Override
    public int update(PracticeRecord practiceRecord) {
        return practiceRecordDao.update(practiceRecord);
    }

    @Override
    public int deleteById(Long id) {
        return practiceRecordDao.deleteById(id);
    }

    @Override
    public List<PracticeRecord> findByUserId(Long userId) {
        return practiceRecordDao.findByUserId(userId);
    }

    @Override
    public int countByUserId(Long userId) {
        return practiceRecordDao.countByUserId(userId);
    }

    @Override
    public int countCorrectByUserId(Long userId) {
        return practiceRecordDao.countCorrectByUserId(userId);
    }
}
