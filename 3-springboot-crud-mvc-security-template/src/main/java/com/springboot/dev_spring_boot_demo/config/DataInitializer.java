package com.springboot.dev_spring_boot_demo.config;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.springboot.dev_spring_boot_demo.dao.TrekRepository;
import com.springboot.dev_spring_boot_demo.dao.UserRepository;
import com.springboot.dev_spring_boot_demo.entity.Trek;
import com.springboot.dev_spring_boot_demo.entity.User;

@Configuration
public class DataInitializer {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private TrekRepository trekRepository;

    @Autowired
    private ApplicationContext applicationContext;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            PasswordEncoder passwordEncoder = applicationContext.getBean(PasswordEncoder.class);
            
            // Kiểm tra xem đã có user admin chưa
            if (!userRepository.existsByUsername("admin")) {
                // Tạo admin user
                User admin = new User(
                        "admin",
                        passwordEncoder.encode("admin"),
                        "Administrator",
                        "admin@example.com",
                        "ROLE_ADMIN"
                );
                userRepository.save(admin);
                System.out.println("Đã tạo tài khoản admin mặc định");
            }

            // Tạo user
            if (!userRepository.existsByUsername("user")) {
                User user = new User(
                        "user",
                        passwordEncoder.encode("user"),
                        "Regular User",
                        "user@example.com",
                        "ROLE_USER"
                );
                userRepository.save(user);
                System.out.println("Đã tạo tài khoản user mặc định");
            }
            
            // Tạo dữ liệu mẫu cho treks
            if (trekRepository.count() == 0) {
                // Trek 1 - sắp tới
                Trek trek1 = new Trek(
                        "Khám phá Sa Pa",
                        "Sa Pa, Lào Cai",
                        "Sa Pa nổi tiếng với những thửa ruộng bậc thang tuyệt đẹp, những ngọn núi hùng vĩ và nền văn hóa đặc sắc của các dân tộc thiểu số. Chuyến đi này sẽ đưa bạn khám phá các làng bản, trekking qua những cánh đồng lúa, leo Fansipan - nóc nhà Đông Dương và tận hưởng ẩm thực địa phương.",
                        LocalDate.now().plusDays(30),
                        3,
                        "Medium",
                        1500000.0,
                        "/default/images/hills.png"
                );
                trekRepository.save(trek1);
                
                // Trek 2 - sắp tới
                Trek trek2 = new Trek(
                        "Chinh phục đỉnh Fansipan",
                        "Fansipan, Sa Pa, Lào Cai",
                        "Fansipan - 'nóc nhà Đông Dương' với độ cao 3.143m. Chuyến đi này sẽ đưa bạn đến với những cảnh quan tuyệt đẹp, thử thách bản thân và chinh phục đỉnh núi cao nhất Việt Nam. Hãy chuẩn bị cho một hành trình đáng nhớ!",
                        LocalDate.now().plusDays(45),
                        2,
                        "Hard",
                        2000000.0,
                        "/default/images/image.png"
                );
                trekRepository.save(trek2);
                
                // Trek 3 - sắp tới
                Trek trek3 = new Trek(
                        "Khám phá Động Phong Nha",
                        "Phong Nha-Kẻ Bàng, Quảng Bình",
                        "Phong Nha-Kẻ Bàng là một kỳ quan thiên nhiên với hệ thống hang động kỳ vĩ. Chuyến đi này sẽ đưa bạn khám phá Hang Sơn Đoòng, Hang Én và các hang động khác, trải nghiệm hoạt động mạo hiểm và tận hưởng vẻ đẹp của thiên nhiên.",
                        LocalDate.now().plusDays(60),
                        4,
                        "Medium",
                        2500000.0,
                        "/default/images/hills.png"
                );
                trekRepository.save(trek3);
                
                System.out.println("Đã tạo dữ liệu mẫu cho treks");
            }
        };
    }
} 