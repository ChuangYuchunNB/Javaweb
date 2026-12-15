package com.example.base;

import java.util.List;

/**
 * 通用 CRUD 泛型接口。
 * 所有 Dao 接口都继承它，从而拥有统一的增删改查方法。
 *
 * @param <T> 实体类型
 */
public interface BaseDao<T> {

    /** 查询全部 */
    List<T> findAll();

    /** 根据主键查询（主键统一使用 Long，对应库里的 BIGINT） */
    T findById(Long id);

    /** 新增一条记录，返回受影响行数 */
    int insert(T t);

    /** 根据主键修改，返回受影响行数 */
    int update(T t);

    /** 根据主键删除，返回受影响行数 */
    int deleteById(Long id);
}