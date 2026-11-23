package com.example.base;

import com.alibaba.druid.pool.DruidDataSource;
import org.apache.ibatis.datasource.DataSourceFactory;

import javax.sql.DataSource;
import java.util.Properties;

/**
 * 自定义 MyBatis 数据源工厂。
 * MyBatis 默认不支持 Druid，实现 DataSourceFactory 后
 * 就能在 mybatis-config.xml 中 <dataSource type="com.example.base.DruidDataSourceFactory"/> 使用。
 */
public class DruidDataSourceFactory implements DataSourceFactory {

    /** Druid 数据源对象 */
    private DruidDataSource dataSource;

    /**
     * MyBatis 会把 <dataSource> 下所有 <property> 打包成 Properties 传进来
     */
    @Override
    public void setProperties(Properties props) {
        dataSource = new DruidDataSource();
        dataSource.setDriverClassName(props.getProperty("driverClassName"));
        dataSource.setUrl(props.getProperty("url"));
        dataSource.setUsername(props.getProperty("username"));
        dataSource.setPassword(props.getProperty("password"));

        // 连接池的最小可用配置
        dataSource.setInitialSize(5);
        dataSource.setMinIdle(5);
        dataSource.setMaxActive(20);
        dataSource.setMaxWait(60000);
    }

    @Override
    public DataSource getDataSource() {
        return dataSource;
    }
}