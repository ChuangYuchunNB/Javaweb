package com.example.service;

import java.util.Map;

/**
 * 学生首页聚合业务接口（阶段 7）。
 *
 * 首页要同时展示"学习计划 + 练习成绩 + 薄弱推荐"三个模块的数据，
 * 如果让 Controller 逐个调 Service、让 JSP 自己拼，会把逻辑散到视图层。
 * 因此约定：首页所需数据由本接口一次性组装成一个 Map 交给 JSP，JSP 只负责 ${} 取值。
 */
public interface StudentHomeService {

    /**
     * 组装学生首页数据。
     *
     * @param userId 学生用户ID
     * @return Map 的 key 约定：
     *         todayTodoCount 今日待完成任务数（Integer）
     *         todayTasks     今日任务列表（List&lt;StudyTask&gt;，含已完成，供页面列标题）
     *         lastPractice   最近一次练习成绩（Map：day/totalCount/correctCount/correctRate；从未答题为 null）
     *         weakTop1       薄弱知识点 Top1（Map，与 StudyStatService.kpStats 行结构相同；没有则为 null）
     */
    Map<String, Object> buildHomeData(Long userId);
}
