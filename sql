-- 1. 建库
CREATE DATABASE IF NOT EXISTS test
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE test;

-- 2. 建表
DROP TABLE IF EXISTS t_user;
CREATE TABLE t_user (
    id          INT          NOT NULL AUTO_INCREMENT COMMENT '主键',
    username    VARCHAR(50)  NOT NULL                  COMMENT '用户名',
    password    VARCHAR(50)  NOT NULL                  COMMENT '密码',
    real_name   VARCHAR(50)  DEFAULT NULL              COMMENT '真实姓名',
    create_time DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '用户表';

-- 3. 初始数据
INSERT INTO t_user (username, password, real_name)
VALUES ('admin', '123456', '管理员');