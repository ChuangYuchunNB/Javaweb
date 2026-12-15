package com.example.dao;

import com.example.base.BaseDao;
import com.example.entity.WrongBook;

import java.util.List;

/**
 * 错题本 Dao 接口。
 * 通用 CRUD 来自 BaseDao；按用户查错题、按用户 + 题目定位错题等特有查询在这里额外声明。
 */
public interface WrongBookDao extends BaseDao<WrongBook> {

    /**
     * 查询某个用户的错题列表，按 last_wrong_time 倒序（最近错的在前）
     *
     * @param userId 用户ID，对应 t_wrong_book.user_id
     * @return 错题列表，查不到返回空集合
     */
    List<WrongBook> findByUserId(Long userId);

    /**
     * 查询某个用户某道题对应的错题记录（错题重做时累加 wrong_count 用）
     *
     * @param userId     用户ID，对应 t_wrong_book.user_id
     * @param questionId 题目ID，对应 t_wrong_book.question_id
     * @return 查到返回 WrongBook，查不到返回 null
     */
    WrongBook findByUserIdAndQuestionId(Long userId, Long questionId);

    /**
     * 统计某个用户的错题总数（错题本角标用）
     *
     * @param userId 用户ID，对应 t_wrong_book.user_id
     * @return 错题条数，没有记录返回 0
     */
    int countByUserId(Long userId);
}
