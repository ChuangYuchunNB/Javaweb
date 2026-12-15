package com.example.service;

import com.example.base.BaseDao;
import com.example.entity.KnowledgePoint;

import java.util.List;

/**
 * 知识点业务接口。
 * 继承 BaseDao<KnowledgePoint> 拥有通用 CRUD，额外提供按课程 / 父节点检索和数量统计能力。
 */
public interface KnowledgePointService extends BaseDao<KnowledgePoint> {

    /**
     * 取某门课程的知识点清单，供知识点树 / 列表页按排序号展示
     *
     * @param courseId 课程主键
     */
    List<KnowledgePoint> findByCourseId(Long courseId);

    /**
     * 取某个父节点的下级知识点，用于逐层展开知识点树
     *
     * @param parentId 父知识点主键，0 表示根节点
     */
    List<KnowledgePoint> findByParentId(Long parentId);

    /**
     * 统计课程下的知识点数量，删除课程前据此判断是否还有知识点挂在该课程上
     *
     * @param courseId 课程主键
     */
    int countByCourseId(Long courseId);
}
