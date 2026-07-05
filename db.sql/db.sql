-- 1. 创建数据库
CREATE DATABASE IF NOT EXISTS pet_manager DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE pet_manager;

-- 2. 用户表
CREATE TABLE IF NOT EXISTS zmy_user (
                                        id INT PRIMARY KEY AUTO_INCREMENT,
                                        username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20) DEFAULT 'user',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 3. 宠物表
CREATE TABLE IF NOT EXISTS zmy_pet (
                                       id INT PRIMARY KEY AUTO_INCREMENT,
                                       name VARCHAR(50) NOT NULL,
    variety VARCHAR(50) NOT NULL,
    age INT NOT NULL,
    gender VARCHAR(10) NOT NULL,
    owner VARCHAR(50) NOT NULL,
    user_id INT NOT NULL,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES zmy_user(id) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 4. 宠物健康表
CREATE TABLE IF NOT EXISTS zmy_pet_health (
                                              id INT PRIMARY KEY AUTO_INCREMENT,
                                              pet_id INT NOT NULL,
                                              weight DECIMAL(5,2) COMMENT '体重(kg)',
    temperature DECIMAL(4,1) COMMENT '体温(℃)',
    mental_state VARCHAR(20) COMMENT '精神状态',
    appetite VARCHAR(20) COMMENT '食欲',
    defecation VARCHAR(20) COMMENT '排便',
    skin_hair VARCHAR(50) COMMENT '毛发皮肤',
    health_level VARCHAR(20) COMMENT '健康等级',
    description TEXT,
    record_time DATETIME COMMENT '记录时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (pet_id) REFERENCES zmy_pet(id) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 5. 疫苗表
CREATE TABLE IF NOT EXISTS zmy_vaccine (
                                           id INT PRIMARY KEY AUTO_INCREMENT,
                                           pet_id INT NOT NULL,
                                           vaccine_type VARCHAR(20),
    vaccine_name VARCHAR(50),
    vaccination_date DATE,
    next_due_date DATE,
    manufacturer VARCHAR(50),
    batch_no VARCHAR(30),
    reminder_days INT DEFAULT 7,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (pet_id) REFERENCES zmy_pet(id) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 6. 驱虫表
CREATE TABLE IF NOT EXISTS zmy_deworm (
                                          id INT PRIMARY KEY AUTO_INCREMENT,
                                          pet_id INT NOT NULL,
                                          drug_name VARCHAR(50),
    deworm_date DATE,
    next_due_date DATE,
    dosage VARCHAR(20),
    method VARCHAR(20),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (pet_id) REFERENCES zmy_pet(id) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 7. 病历表
CREATE TABLE IF NOT EXISTS zmy_medical_record (
                                                  id INT PRIMARY KEY AUTO_INCREMENT,
                                                  pet_id INT NOT NULL,
                                                  symptom VARCHAR(200),
    onset_date DATE,
    diagnosis VARCHAR(200),
    doctor_advice VARCHAR(300),
    medicine_name VARCHAR(100),
    dosage VARCHAR(30),
    treatment_method VARCHAR(30),
    revisit_date DATE,
    attachment_path VARCHAR(500),
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (pet_id) REFERENCES zmy_pet(id) ON DELETE CASCADE
    ) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 8. 插入默认管理员账号（可选）
INSERT IGNORE INTO zmy_user (username, password, role) VALUES ('admin', '123456', 'admin');