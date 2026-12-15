package com.example.dao;

import com.example.base.BaseDao;
import com.example.entity.KnowledgePoint;

import java.util.List;

/**
 * 知识点 Dao 接口。
 * 通用 CRUD 来自 BaseDao；知识点特有的操作（按课程、按父节点查询、数量统计）在这里额外声明。
 */
public interface KnowledgePointDao extends BaseDao<KnowledgePoint> {

    /**
     * 查询某课程下的全部知识点
     *
     * @param courseId 课程主键，对应 t_course.id
     * @return 按 sort_no、id 升序排列的知识点列表，没有则返回空集合
     */
    List<KnowledgePoint> findByCourseId(Long courseId);

    /**
     * 查询某父节点下的直接子知识点
     *
     * @param parentId 父知识点主键，0 表示查根节点
     * @return 该父节点下的子知识点列表，没有则返回空集合
     */
    List<KnowledgePoint> findByParentId(Long parentId);

    /**
     * 统计某课程下的知识点数量
     *
     * @param courseId 课程主键，对应 t_course.id
     * @return 知识点条数，没有时返回 0
     */
    int countByCourseId(Long courseId);
}
