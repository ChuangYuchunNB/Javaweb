package com.example.service;

import java.util.List;
import java.util.Map;

/**
 * 学习统计与错题本业务接口（阶段 6）。
 *
 * 所有统计数字都来自 t_practice_record 的 SQL 聚合，本层只做"取数 + 简单规则加工"：
 * 错题去重由 SQL 完成；近 7 天补零、薄弱知识点判定在本层完成。
 *
 * 关于"智能"的说明：本系统的薄弱知识点推荐是<b>基于规则的智能</b>（正确率阈值 + 最小样本数），
 * 不调用任何外部大模型 API。若未来接入大模型，只需把本接口中的 weakKpList 抽象成
 * RecommendationService.recommendWeakKp(userId)，现有实现作为规则版默认实现，
 * 再新增一个大模型实现类即可，Controller 与 JSP 不用改。
 */
public interface StudyStatService {

    /**
     * 错题本：当前用户答错过的题目（按题目去重），含错误次数与最近答错时间。
     *
     * @param userId 学生用户ID
     * @return 每行一个 Map：questionId / stem / questionType / difficulty / kpId / kpName /
     *         courseName / wrongCount / lastWrongTime
     */
    List<Map<String, Object>> wrongList(Long userId);

    /**
     * 学习统计总览。
     *
     * @param userId 学生用户ID
     * @return Map：totalCount 总答题数、correctCount 答对数、correctRate 正确率（百分比）
     */
    Map<String, Object> overview(Long userId);

    /**
     * 按知识点分组的正确率排行（正确率低的在前）。
     *
     * @param userId 学生用户ID
     * @return 每行：kpId / kpName / courseName / totalCount / correctCount / correctRate / lastTime
     */
    List<Map<String, Object>> kpStats(Long userId);

    /**
     * 近 7 天每日答题量，连续 7 天（含今天），没有答题的日期补 0。
     * 同时算好 percent（当天答题数 / 7 天中最大答题数 * 100），供页面画纯 CSS 条形图。
     *
     * @param userId 学生用户ID
     * @return 固定 7 行：day(yyyy-MM-dd) / totalCount / correctCount / percent
     */
    List<Map<String, Object>> dailyStats(Long userId);

    /**
     * 薄弱知识点推荐（规则版"智能"）：在知识点正确率排行中筛出符合薄弱规则的行。
     * 规则参数（正确率阈值 60%、最小答题数 3 次）定义在实现类的常量里。
     *
     * @param userId 学生用户ID
     * @return 行结构与 kpStats 相同，按正确率升序
     */
    List<Map<String, Object>> weakKpList(Long userId);
}
