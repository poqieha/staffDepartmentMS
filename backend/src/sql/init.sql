-- init.sql
-- 创建数据库 (请根据实际情况修改)
CREATE
    DATABASE IF NOT EXISTS emp_dept_sys
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE
    emp_dept_sys;

-- 1. 部门信息功能模块
DROP TABLE IF EXISTS `dept`;
CREATE TABLE `dept`
(
    `id`          INT(11)     NOT NULL AUTO_INCREMENT COMMENT '部门ID',
    `name`        VARCHAR(50) NOT NULL COMMENT '部门名称',
    `description` VARCHAR(200) DEFAULT NULL COMMENT '部门描述',
    PRIMARY KEY (`id`)
) ENGINE = INNODB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8mb4 COMMENT ='部门表';

-- 2. 员工信息功能模块
DROP TABLE IF EXISTS `employee`;
CREATE TABLE `employee`
(
    `id`      INT(11)     NOT NULL AUTO_INCREMENT COMMENT '员工ID',
    `name`    VARCHAR(50) NOT NULL COMMENT '员工姓名',
    `gender`  CHAR(1)        DEFAULT NULL COMMENT '性别 M/F',
    `phone`   VARCHAR(20)    DEFAULT NULL COMMENT '手机号',
    `salary`  DECIMAL(10, 2) DEFAULT NULL COMMENT '工资',
    `dept_id` INT(11)        DEFAULT NULL COMMENT '所属部门ID',
    PRIMARY KEY (`id`),
    KEY `fk_emp_dept` (`dept_id`),
    CONSTRAINT `fk_emp_dept` FOREIGN KEY (`dept_id`) REFERENCES `dept` (`id`) ON DELETE SET NULL
) ENGINE = INNODB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8mb4 COMMENT ='员工表';

-- 3. 员工考勤功能模块
DROP TABLE IF EXISTS `attendance`;
CREATE TABLE `attendance`
(
    `id`              INT(11)     NOT NULL AUTO_INCREMENT COMMENT '考勤记录ID',
    `emp_id`          INT(11)     NOT NULL COMMENT '员工ID',
    `attendance_date` DATE        NOT NULL COMMENT '考勤日期',
    `status`          VARCHAR(20) NOT NULL COMMENT '考勤状态: 正常/迟到/早退/缺勤',
    `remark`          VARCHAR(200) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`id`),
    KEY `fk_att_emp` (`emp_id`),
    CONSTRAINT `fk_att_emp` FOREIGN KEY (`emp_id`) REFERENCES `employee` (`id`) ON DELETE CASCADE
) ENGINE = INNODB
  AUTO_INCREMENT = 1
  DEFAULT CHARSET = utf8mb4 COMMENT ='员工考勤表';

-- 插入示例数据
INSERT INTO `dept` (`name`, `description`)
VALUES ('技术部', '负责产品研发和技术支持'),
       ('市场部', '负责市场营销和品牌推广'),
       ('人力资源部', '负责招聘和员工关系');

INSERT INTO `employee` (`name`, `gender`, `phone`, `salary`, `dept_id`)
VALUES ('张三', 'M', '13800138001', 15000.00, 1),
       ('李四', 'F', '13800138002', 12000.00, 1),
       ('王五', 'M', '13800138003', 10000.00, 2),
       ('赵六', 'F', '13800138004', 8000.00, 3);

INSERT INTO `attendance` (`emp_id`, `attendance_date`, `status`, `remark`)
VALUES (1, '2024-03-01', '正常', ''),
       (1, '2024-03-02', '迟到', '交通拥堵'),
       (2, '2024-03-01', '正常', ''),
       (3, '2024-03-01', '缺勤', '病假');