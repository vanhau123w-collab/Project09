package LapTrinhWeb.Thymeleaf.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import LapTrinhWeb.Thymeleaf.model.Role;
import LapTrinhWeb.Thymeleaf.model.User;
import LapTrinhWeb.Thymeleaf.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;

@Component
public class InitialDataLoader implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Tạo admin account nếu chưa tồn tại
        if (userRepository.findByEmail("admin@example.com").isEmpty()) {
            User admin = new User();
            admin.setFullname("Quản Trị Viên");
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setPhone("0123456789");
            admin.setRole(Role.ROLE_ADMIN);
            userRepository.save(admin);
            System.out.println("✅ Admin account created: admin@example.com / admin123");
        }

        // Tạo user account mẫu nếu chưa tồn tại
        if (userRepository.findByEmail("user@example.com").isEmpty()) {
            User user = new User();
            user.setFullname("Người Dùng Test");
            user.setEmail("user@example.com");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setPhone("0987654321");
            user.setRole(Role.ROLE_USER);
            userRepository.save(user);
            System.out.println("✅ User account created: user@example.com / user123");
        }
    }
}
