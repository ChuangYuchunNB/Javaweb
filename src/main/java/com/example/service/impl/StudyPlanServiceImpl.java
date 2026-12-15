package com.example.service.impl;

import com.example.dao.KnowledgePointDao;
import com.example.dao.StudyPlanDao;
import com.example.dao.StudyTaskDao;
import com.example.dao.impl.KnowledgePointDaoImpl;
import com.example.dao.impl.StudyPlanDaoImpl;
import com.example.dao.impl.StudyTaskDaoImpl;
import com.example.entity.KnowledgePoint;
import com.example.entity.StudyPlan;
import com.example.entity.StudyTask;
import com.example.service.StudyPlanService;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 学习计划业务实现类（阶段 7：计划 + 任务门面）。
 * 计划本身仍是简单 CRUD；学生日常操作的是"任务"（选知识点 + 日期），由本类负责挂到默认计划下。
 */
public class StudyPlanServiceImpl implements StudyPlanService {

    /** 自动创建的默认计划标题 */
    private static final String DEFAULT_PLAN_TITLE = "我的学习计划";

    /** 任务状态：0 未完成 */
    private static final int TASK_STATUS_TODO = 0;

    /** 计划状态：0 进行中 */
    private static final int PLAN_STATUS_DOING = 0;

    /** 直接 new Dao 实现，示例工程不引入依赖注入 */
    private final StudyPlanDao studyPlanDao = new StudyPlanDaoImpl();
    private final StudyTaskDao studyTaskDao = new StudyTaskDaoImpl();
    private final KnowledgePointDao knowledgePointDao = new KnowledgePointDaoImpl();

    @Override
    public List<StudyPlan> findAll() {
        return studyPlanDao.findAll();
    }

    @Override
    public StudyPlan findById(Long id) {
        return studyPlanDao.findById(id);
    }

    @Override
    public int insert(StudyPlan studyPlan) {
        return studyPlanDao.insert(studyPlan);
    }

    @Override
    public int update(StudyPlan studyPlan) {
        return studyPlanDao.update(studyPlan);
    }

    @Override
    public int deleteById(Long id) {
        return studyPlanDao.deleteById(id);
    }

    @Override
    public List<StudyPlan> findByUserId(Long userId) {
        return studyPlanDao.findByUserId(userId);
    }

    @Override
    public List<StudyPlan> findByUserIdAndStatus(Long userId, Integer status) {
        return studyPlanDao.findByUserIdAndStatus(userId, status);
    }

    @Override
    public List<Map<String, Object>> taskList(Long userId, Integer status) {
        return studyTaskDao.findDetailByUserId(userId, status);
    }

    @Override
    public void addTask(Long userId, Long kpId, String taskTitle, LocalDate planDate, String remark) {
        if (kpId == null || planDate == null) {
            throw new IllegalArgumentException("请选择知识点并填写计划日期");
        }
        KnowledgePoint kp = knowledgePointDao.findById(kpId);
        if (kp == null) {
            throw new IllegalArgumentException("所选知识点不存在，请重新选择");
        }
        StudyTask task = new StudyTask();
        task.setPlanId(ensureDefaultPlan(userId));
        task.setUserId(userId);
        task.setKpId(kpId);
        String title = trim(taskTitle);
        // 标题留空时给一个可读的默认标题，列表页不至于出现空白行
        task.setTaskTitle(title.isEmpty() ? "学习「" + kp.getKpName() + "」" : title);
        task.setPlanDate(java.sql.Date.valueOf(planDate));
        task.setStatus(TASK_STATUS_TODO);
        task.setRemark(trim(remark));
        studyTaskDao.insert(task);
    }

    @Override
    public boolean finishTask(Long taskId, Long userId) {
        if (ownedTask(taskId, userId) == null) {
            return false;
        }
        return studyTaskDao.finish(taskId) > 0;
    }

    @Override
    public boolean deleteTask(Long taskId, Long userId) {
        if (ownedTask(taskId, userId) == null) {
            return false;
        }
        return studyTaskDao.deleteById(taskId) > 0;
    }

    @Override
    public int todayTodoCount(Long userId) {
        // "今日"用 JDK8 自带的 java.time.LocalDate 判定，再转成 java.sql.Date 传给 SQL
        return studyTaskDao.countByUserIdAndPlanDate(userId, java.sql.Date.valueOf(LocalDate.now()), TASK_STATUS_TODO);
    }

    @Override
    public List<StudyTask> todayTasks(Long userId) {
        return studyTaskDao.findByUserIdAndPlanDate(userId, java.sql.Date.valueOf(LocalDate.now()));
    }

    @Override
    public List<Map<String, Object>> teacherTaskList(Long teacherId) {
        return studyTaskDao.findDetailByTeacherId(teacherId);
    }

    @Override
    public Long ensureDefaultPlan(Long userId) {
        List<StudyPlan> plans = studyPlanDao.findByUserId(userId);
        if (!plans.isEmpty()) {
            return plans.get(0).getId();
        }
        StudyPlan plan = new StudyPlan();
        plan.setUserId(userId);
        plan.setPlanTitle(DEFAULT_PLAN_TITLE);
        plan.setStartDate(new java.util.Date());
        plan.setTargetDesc("系统自动创建，用于承载学生在「学习计划」中添加的每日任务");
        plan.setStatus(PLAN_STATUS_DOING);
        studyPlanDao.insert(plan);
        // 主键由 Mapper 的 useGeneratedKeys 回填
        return plan.getId();
    }

    /** 取任务并校验归属：不存在或不是本人的任务都返回 null，防止越权改别人的计划 */
    private StudyTask ownedTask(Long taskId, Long userId) {
        StudyTask task = (taskId == null ? null : studyTaskDao.findById(taskId));
        return (task != null && task.getUserId().equals(userId) ? task : null);
    }

    /** 去首尾空格，null 转为空串 */
    private String trim(String value) {
        return (value == null ? "" : value.trim());
    }
}
