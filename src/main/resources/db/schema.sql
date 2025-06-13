CREATE DATABASE IF NOT EXISTS elder_care DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE elder_care;

CREATE TABLE IF NOT EXISTS `staff` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `username` VARCHAR(50) NOT NULL COMMENT '用户名',
    `password` VARCHAR(100) NOT NULL COMMENT '密码',
    `real_name` VARCHAR(50) NOT NULL COMMENT '真实姓名',
    `phone` VARCHAR(20) NOT NULL COMMENT '手机号',
    `role` VARCHAR(20) NOT NULL COMMENT '角色(admin/nurse/doctor)',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`),
    KEY `idx_phone` (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='员工信息表';

-- 插入测试数据
INSERT INTO `staff` (`username`, `password`, `real_name`, `phone`, `role`) VALUES
('admin', 'e10adc3949ba59abbe56e057f20f883e', '管理员', '13800138000', 'admin'),
('zhangsan', 'e10adc3949ba59abbe56e057f20f883e', '张三', '13800138001', 'nurse'),
('lisi', 'e10adc3949ba59abbe56e057f20f883e', '李四', '13800138002', 'doctor');

CREATE TABLE IF NOT EXISTS `elderly` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` VARCHAR(50) NOT NULL COMMENT '姓名',
    `gender` TINYINT NOT NULL COMMENT '性别(0-女，1-男)',
    `age` INT NOT NULL COMMENT '年龄',
    `id_card` VARCHAR(18) NOT NULL COMMENT '身份证号',
    `phone` VARCHAR(20) NOT NULL COMMENT '联系电话',
    `emergency_contact` VARCHAR(50) NOT NULL COMMENT '紧急联系人',
    `emergency_phone` VARCHAR(20) NOT NULL COMMENT '紧急联系人电话',
    `health_status` TEXT COMMENT '健康状况',
    `room_id` INT NOT NULL COMMENT '房间号',
    `care_level` TINYINT NOT NULL COMMENT '护理等级(1-轻度，2-中度，3-重度)',
    `status` TINYINT NOT NULL DEFAULT 1 COMMENT '状态(0-已退住，1-在住)',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_id_card` (`id_card`),
    KEY `idx_room_id` (`room_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='老人信息表';

-- 添加测试数据
INSERT INTO `elderly` (
    `name`, `gender`, `age`, `id_card`, `phone`,
    `emergency_contact`, `emergency_phone`, `health_status`,
    `room_id`, `care_level`, `status`
) VALUES 
('王老太', 0, 75, '110101194807154321', '13900139000', '王小明', '13800138000', '高血压，糖尿病', 101, 2, 1),
('李大爷', 1, 80, '110101194307154322', '13900139001', '李小红', '13800138001', '心脏病', 102, 2, 1);

-- 添加更多测试数据
INSERT INTO `elderly` (
    `name`, `gender`, `age`, `id_card`, `phone`,
    `emergency_contact`, `emergency_phone`, `health_status`,
    `room_id`, `care_level`, `status`
) VALUES 
-- 轻度护理（care_level = 1）
('张大妈', 0, 68, '110101195507154323', '13900139002', '张小强', '13800138002', '关节炎', 201, 1, 1),
('赵爷爷', 1, 72, '110101195207154324', '13900139003', '赵明', '13800138003', '轻度失眠', 202, 1, 1),
('钱奶奶', 0, 70, '110101195407154325', '13900139004', '钱小花', '13800138004', '高血压', 203, 1, 1),

-- 中度护理（care_level = 2）
('孙大爷', 1, 78, '110101194607154326', '13900139005', '孙小明', '13800138005', '糖尿病,高血压', 301, 2, 1),
('周婆婆', 0, 82, '110101194207154327', '13900139006', '周小梅', '13800138006', '心脏病,关节炎', 302, 2, 1),
('吴老先生', 1, 76, '110101194807154328', '13900139007', '吴小军', '13800138007', '轻度中风后遗症', 303, 2, 1),

-- 重度护理（care_level = 3）
('郑老太', 0, 85, '110101193907154329', '13900139008', '郑大力', '13800138008', '帕金森,高血压', 401, 3, 1),
('王大爷', 1, 88, '110101193607154330', '13900139009', '王小李', '13800138009', '老年痴呆', 402, 3, 1),
('刘奶奶', 0, 86, '110101193807154331', '13900139010', '刘小娟', '13800138010', '中风,糖尿病', 403, 3, 1),

-- 已退住的老人（status = 0）
('陈大妈', 0, 73, '110101195107154332', '13900139011', '陈小云', '13800138011', '已康复出院', 501, 1, 0),
('杨爷爷', 1, 75, '110101194907154333', '13900139012', '杨小波', '13800138012', '已康复出院', 502, 2, 0),
('马老太', 0, 82, '110101194207154334', '13900139013', '马小龙', '13800138013', '已故', 503, 3, 0);

CREATE TABLE IF NOT EXISTS `care_task` (
    `task_id` VARCHAR(20) NOT NULL COMMENT '任务ID',
    `elderly_id` BIGINT NOT NULL COMMENT '老人ID',
    `care_type` TINYINT NOT NULL COMMENT '护理类型(1-日常护理,2-医疗护理,3-特殊护理)',
    `scheduled_time` DATETIME NOT NULL COMMENT '计划护理时间',
    `status` TINYINT NOT NULL COMMENT '任务状态(0-未开始,1-进行中,2-已完成)',
    `required_actions` VARCHAR(255) COMMENT '所需执行操作(逗号分隔)',
    `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`task_id`),
    KEY `idx_elderly_id` (`elderly_id`),
    KEY `idx_scheduled_time` (`scheduled_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='护理任务表';

-- 在care_task表中添加测试数据
INSERT INTO `care_task` (
    `task_id`, `elderly_id`, `care_type`, `scheduled_time`, 
    `status`, `required_actions`
) VALUES 
-- 未开始的任务
('TASK_20240315001', 1, 1, '2024-03-15 09:00:00', 0, '血压监测,服药提醒'),
('TASK_20240315002', 2, 2, '2024-03-15 10:00:00', 0, '换药,伤口护理'),
('TASK_20240315003', 3, 1, '2024-03-15 11:00:00', 0, '协助进食,运动康复'),

-- 进行中的任务
('TASK_20240315004', 4, 2, '2024-03-15 14:00:00', 1, '输液护理,体温监测'),
('TASK_20240315005', 5, 3, '2024-03-15 15:00:00', 1, '心电监护,呼吸治疗'),

-- 已完成的任务
('TASK_20240315006', 6, 1, '2024-03-15 08:00:00', 2, '晨间护理,血糖监测'),
('TASK_20240315007', 7, 2, '2024-03-15 08:30:00', 2, '注射胰岛素,血压监测'); 