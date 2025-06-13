ALTER TABLE room
ADD COLUMN current_occupancy INT DEFAULT 0 COMMENT '当前入住人数' AFTER max_capacity,
ADD COLUMN care_level INT DEFAULT 1 COMMENT '护理等级：1-轻度，2-中度，3-重度' AFTER status,
ADD COLUMN gender_restriction INT DEFAULT 0 COMMENT '性别限制：0-不限，1-女，2-男' AFTER care_level; 