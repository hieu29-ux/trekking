-- Tạo bảng treks
DROP TABLE IF EXISTS treks;
CREATE TABLE treks (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    location VARCHAR(255) NOT NULL,
    description CLOB,
    date DATE NOT NULL,
    duration INT,
    difficulty VARCHAR(50),
    price DECIMAL(10, 2),
    image_url VARCHAR(255)
);

-- Tạo bảng users
DROP TABLE IF EXISTS users;
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    role VARCHAR(20) NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE
);

-- Thêm một số dữ liệu mẫu
INSERT INTO treks (name, location, description, date, duration, difficulty, price, image_url)
VALUES 
('Chuyến đi Leo núi Fansipan', 'Sapa, Việt Nam', 'Trải nghiệm chuyến đi leo núi cao nhất Việt Nam. Ngắm nhìn cảnh quan tuyệt đẹp với hướng dẫn viên chuyên nghiệp.', '2024-06-15', 3, 'Hard', 199.99, NULL),
('Khám phá rừng Cúc Phương', 'Ninh Bình, Việt Nam', 'Khám phá vườn quốc gia Cúc Phương với nhiều loài sinh vật quý hiếm và thiên nhiên đa dạng.', '2024-07-20', 2, 'Medium', 149.50, NULL),
('Trekking Thung lũng Mai Châu', 'Hòa Bình, Việt Nam', 'Đi bộ qua những bản làng dân tộc Thái, ngắm nhìn ruộng bậc thang và tìm hiểu văn hóa địa phương.', '2024-08-05', 2, 'Easy', 99.99, NULL);

-- Thêm tài khoản admin mặc định (mật khẩu: admin), đã được mã hóa bằng BCrypt
INSERT INTO users (username, password, full_name, email, role, enabled)
VALUES ('admin', '$2a$10$rrtR5tPGpgJ/Fy7bUSyS0.GmzSUBK7skl5HJ9jGeeQ0vDSSsO9qQW', 'Administrator', 'admin@example.com', 'ROLE_ADMIN', true); 