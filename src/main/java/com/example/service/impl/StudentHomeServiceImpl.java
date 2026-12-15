package com.example.service.impl;

import com.example.dao.PracticeRecordDao;
import com.example.dao.impl.PracticeRecordDaoImpl;
import com.example.service.StudentHomeService;
import com.example.service.StudyPlanService;
import com.example.service.StudyStatService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学生首页聚合业务实现类。
 * 复用阶段 6 的 StudyStatService（薄弱知识点）与阶段 7 的 StudyPlanService（今日待办），
 * 不重复写统计 SQL；本类只做"取数 + 放进 Map"。
 */
public class StudentHomeServiceImpl implements StudentHomeService {

    private final StudyPlanService studyPlanService = new StudyPlanServiceImpl();
    private final StudyStatService studyStatService = new StudyStatServiceImpl();
    private final PracticeRecordDao practiceRecordDao = new PracticeRecordDaoImpl();

    @Override
    public Map<String, Object> buildHomeData(Long userId) {
        Map<String, Object> data = new HashMap<>();
        // 1. 今日待办：任务数 + 任务明细（"今日"判定在 StudyPlanService 里用 LocalDate 完成）
        data.put("todayTodoCount", studyPlanService.todayTodoCount(userId));
        data.put("todayTasks", studyPlanService.todayTasks(userId));
        // 2. 最近一次练习正确率：约定为"最近一个答题日"的正确率，没有记录时为 null
        data.put("lastPractice", practiceRecordDao.statLastPracticeDay(userId));
        // 3. 薄弱知识点 Top1：weakKpList 已按正确率升序，第一条就是最弱的
        List<Map<String, Object>> weakList = studyStatService.weakKpList(userId);
        data.put("weakTop1", weakList.isEmpty() ? null : weakList.get(0));
        return data;
    }
}
