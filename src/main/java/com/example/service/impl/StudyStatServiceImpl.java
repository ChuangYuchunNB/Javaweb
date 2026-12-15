package com.example.service.impl;

import com.example.dao.PracticeRecordDao;
import com.example.dao.impl.PracticeRecordDaoImpl;
import com.example.service.StudyStatService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 学习统计与错题本业务实现类。
 * SQL 聚合见 PracticeRecordMapper.xml，本类只负责规则加工：薄弱判定、近 7 天补零、条形图百分比。
 */
public class StudyStatServiceImpl implements StudyStatService {

    /** 薄弱规则参数 1：知识点正确率低于该百分比才判定为薄弱（60 表示 60%） */
    private static final BigDecimal WEAK_RATE_THRESHOLD = new BigDecimal("60");

    /** 薄弱规则参数 2：该知识点至少答过这么多次才参与判定，避免"只答 1 题且答错"就误判为薄弱 */
    private static final int WEAK_MIN_TOTAL = 3;

    /** 每日答题量统计的天数（含今天） */
    private static final int DAILY_DAYS = 7;

    private final PracticeRecordDao practiceRecordDao = new PracticeRecordDaoImpl();

    @Override
    public List<Map<String, Object>> wrongList(Long userId) {
        return practiceRecordDao.findWrongSummaryByUserId(userId);
    }

    @Override
    public Map<String, Object> overview(Long userId) {
        return practiceRecordDao.statOverviewByUserId(userId);
    }

    @Override
    public List<Map<String, Object>> kpStats(Long userId) {
        return practiceRecordDao.statByKp(userId);
    }

    @Override
    public List<Map<String, Object>> weakKpList(Long userId) {
        // 规则版"智能"：直接复用按知识点分组的统计结果，按阈值过滤，不额外查库
        List<Map<String, Object>> result = new ArrayList<>();
        for (Map<String, Object> row : kpStats(userId)) {
            int total = ((Number) row.get("totalCount")).intValue();
            BigDecimal rate = toDecimal(row.get("correctRate"));
            if (total >= WEAK_MIN_TOTAL && rate != null && rate.compareTo(WEAK_RATE_THRESHOLD) < 0) {
                result.add(row);
            }
        }
        return result;
    }

    @Override
    public List<Map<String, Object>> dailyStats(Long userId) {
        List<Map<String, Object>> rows = practiceRecordDao.statLast7Days(userId);
        Map<String, Map<String, Object>> byDay = new HashMap<>();
        int max = 1;
        for (Map<String, Object> row : rows) {
            // DATE(practice_time) 返回 java.sql.Date，toString 恰好是 yyyy-MM-dd
            byDay.put(String.valueOf(row.get("day")), row);
            max = Math.max(max, ((Number) row.get("totalCount")).intValue());
        }
        List<Map<String, Object>> result = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (int i = DAILY_DAYS - 1; i >= 0; i--) {
            String day = today.minusDays(i).toString();
            result.add(buildDay(day, byDay.get(day), max));
        }
        return result;
    }

    /** 组装某一天的统计行；当天没有记录就补 0，并按 7 天中的最大值算条形图百分比 */
    private Map<String, Object> buildDay(String day, Map<String, Object> row, int max) {
        int total = (row == null ? 0 : ((Number) row.get("totalCount")).intValue());
        int correct = (row == null ? 0 : ((Number) row.get("correctCount")).intValue());
        Map<String, Object> item = new HashMap<>();
        item.put("day", day);
        item.put("totalCount", total);
        item.put("correctCount", correct);
        item.put("percent", total * 100 / max);
        return item;
    }

    /** 把 SQL 返回的数值安全转成 BigDecimal；null 或非法值返回 null，由调用方决定如何处理 */
    private BigDecimal toDecimal(Object value) {
        if (value == null) {
            return null;
        }
        try {
            return new BigDecimal(String.valueOf(value));
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
