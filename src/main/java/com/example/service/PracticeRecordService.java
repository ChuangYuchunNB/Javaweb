package com.example.service;

import com.example.base.BaseDao;
import com.example.entity.PracticeRecord;

import java.util.List;

/**
 * 答题记录业务接口。
 * 继承 BaseDao<PracticeRecord> 拥有通用 CRUD，额外提供答题历史与正确率统计所需的查询。
 */
public interface PracticeRecordService extends BaseDao<PracticeRecord> {

    /**
     * 查询某个用户的答题历史，按 practice_time 倒序（学习记录页用）
     *
     * @param userId 用户ID，对应 t_practice_record.user_id
     * @return 答题记录列表，查不到返回空集合
     */
    List<PracticeRecord> findByUserId(Long userId);

    /**
     * 统计某个用户累计答题数（用于展示学习进度）
     *
     * @param userId 用户ID，对应 t_practice_record.user_id
     * @return 答题总数，没有记录返回 0
     */
    int countByUserId(Long userId);

    /**
     * 统计某个用户累计答对题数（与总答题数相除即可算正确率）
     *
     * @param userId 用户ID，对应 t_practice_record.user_id
     * @return 答对总数，没有记录返回 0
     */
    int countCorrectByUserId(Long userId);
}
