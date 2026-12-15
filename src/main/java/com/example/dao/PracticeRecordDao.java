package com.example.dao;

import com.example.base.BaseDao;
import com.example.entity.PracticeRecord;

import java.util.List;
import java.util.Map;

/**
 * 答题记录 Dao 接口。
 * 通用 CRUD 来自 BaseDao；按用户查记录、统计答题数等特有查询在这里额外声明。
 */
public interface PracticeRecordDao extends BaseDao<PracticeRecord> {

    /**
     * 查询某个用户的全部答题记录，按 practice_time 倒序（最近的在前）
     *
     * @param userId 用户ID，对应 t_practice_record.user_id
     * @return 答题记录列表，查不到返回空集合
     */
    List<PracticeRecord> findByUserId(Long userId);

    /**
     * 统计某个用户的答题总数
     *
     * @param userId 用户ID，对应 t_practice_record.user_id
     * @return 答题记录条数，没有记录返回 0
     */
    int countByUserId(Long userId);

    /**
     * 统计某个用户答对的题数（只统计 is_correct = 1 的记录）
     *
     * @param userId 用户ID，对应 t_practice_record.user_id
     * @return 答对条数，没有记录返回 0
     */
    int countCorrectByUserId(Long userId);

    /**
     * 错题本：查询某用户答错过的题目，按题目去重，并统计每题的错误次数与最近答错时间。
     * 联表取题干、知识点名、课程名，结果用 Map 承载（key 为列别名）。
     *
     * @param userId 用户ID
     * @return 每行一道错题，按错误次数降序、最近答错时间降序；没有错题返回空集合
     */
    List<Map<String, Object>> findWrongSummaryByUserId(Long userId);

    /**
     * 学习统计总览：某用户的总答题数、答对数、正确率（百分比，保留 1 位小数）。
     *
     * @param userId 用户ID
     * @return 单行 Map，key 为 totalCount / correctCount / correctRate
     */
    Map<String, Object> statOverviewByUserId(Long userId);

    /**
     * 按知识点分组统计某用户的答题数、答对数、正确率，用于正确率排行与薄弱知识点判定。
     *
     * @param userId 用户ID
     * @return 每个知识点一行，按正确率升序（低的在前）；没有记录返回空集合
     */
    List<Map<String, Object>> statByKp(Long userId);

    /**
     * 近 7 天（含今天）某用户的每日答题量，按 DATE(practice_time) 分组。
     * 只返回有记录的日期，没有的日期由 Service 层补 0。
     *
     * @param userId 用户ID
     * @return 每天一行，key 为 day / totalCount / correctCount，按日期升序
     */
    List<Map<String, Object>> statLast7Days(Long userId);

    /**
     * 取"最近一次练习"的成绩：按答题日期分组，取最近一个有答题记录的日期。
     * 本工程没有"练习轮次"表，因此把"同一天内的连续答题"视为一次练习。
     *
     * @param userId 用户ID
     * @return 单行 Map：day(yyyy-MM-dd) / totalCount / correctCount / correctRate；从未答题返回 null
     */
    Map<String, Object> statLastPracticeDay(Long userId);
}
