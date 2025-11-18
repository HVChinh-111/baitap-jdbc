CREATE DATABASE IF NOT EXISTS `bai-tap-jdbc` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE `bai-tap-jdbc`;
CREATE TABLE IF NOT EXISTS students (
    id VARCHAR(50) PRIMARY KEY COMMENT 'Mã sinh viên (khoá chính)',
    name VARCHAR(100) NOT NULL COMMENT 'Họ tên sinh viên',
    className VARCHAR(50) NOT NULL COMMENT 'Lớp',
    gpa DOUBLE NOT NULL COMMENT 'Điểm trung bình (0.0 - 4.0)'
);
INSERT INTO students (id, name, className, gpa) VALUES
('B21DCCN001', 'Nguyễn Văn A', 'D21CQCN01-B', 3.5),
('B21DCCN002', 'Trần Thị B', 'D21CQCN01-B', 3.8),
('B21DCCN003', 'Lê Văn C', 'D21CQCN02-B', 3.2),
('B21DCCN004', 'Phạm Thị D', 'D21CQCN02-B', 3.9)
ON DUPLICATE KEY UPDATE id=id;
