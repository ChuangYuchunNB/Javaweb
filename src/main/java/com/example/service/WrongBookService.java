package com.example.service;

import com.example.base.BaseDao;
import com.example.entity.WrongBook;

import java.util.List;

/**
 * 错题本业务接口。
 * 继承 BaseDao<WrongBook> 拥有通用 CRUD，额外提供错题列表、单题错题定位和错题数量统计。
 */
public interface WrongBookService extends BaseDao<WrongBook> {

    /**
     * 查询某个用户的错题本列表，按 last_wrong_time 倒序（错题本页面用）
     *
     * @param userId 用户ID，对应 t_wrong_book.user_id
     * @return 错题列表，查不到返回空集合
     */
    List<WrongBook> findByUserId(Long userId);

    /**
     * 查询某个用户某道题的错题记录：存在就累加答错次数，不存在就新增一条
     *
     * @param userId     用户ID，对应 t_wrong_book.user_id
     * @param questionId 题目ID，对应 t_wrong_book.question_id
     * @return 查到返回 WrongBook，查不到返回 null
     */
    WrongBook findByUserIdAndQuestionId(Long userId, Long questionId);

    /**
     * 统计某个用户的错题总数（首页 / 菜单角标展示用）
     *
     * @param userId 用户ID，对应 t_wrong_book.user_id
     * @return 错题总数，没有记录返回 0
     */
    int countByUserId(Long userId);
}
