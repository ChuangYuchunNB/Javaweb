package com.example.base;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.InputStream;

/**
 * MyBatis 工具类：负责创建 SqlSessionFactory 并提供 SqlSession。
 * 只做一件事——把 MyBatis 的初始化收口到一个地方。
 */
public class MyBatisUtil {

    /** 全局唯一的工厂，静态代码块中只创建一次 */
    private static final SqlSessionFactory FACTORY;

    static {
        try (InputStream in = Resources.getResourceAsStream("mybatis-config.xml")) {
            FACTORY = new SqlSessionFactoryBuilder().build(in);
        } catch (Exception e) {
            // 初始化失败直接抛出，避免后续拿到 null
            throw new RuntimeException("MyBatis 初始化失败", e);
        }
    }

    /** 私有构造，禁止 new */
    private MyBatisUtil() {
    }

    /**
     * 获取一个自动提交事务的 SqlSession。
     * 初学者示例里不手动 commit，减少出错。
     */
    public static SqlSession getSession() {
        return FACTORY.openSession(true);
    }
}