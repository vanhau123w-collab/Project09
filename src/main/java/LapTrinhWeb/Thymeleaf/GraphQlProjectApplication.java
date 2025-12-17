package LapTrinhWeb.Thymeleaf;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import LapTrinhWeb.Thymeleaf.model.Role;
import LapTrinhWeb.Thymeleaf.model.User;
import LapTrinhWeb.Thymeleaf.service.UserService;

@SpringBootApplication
public class GraphQlProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(GraphQlProjectApplication.class, args);
	}

	@Bean
	public CommandLineRunner initData(UserService userService) {
		return args -> {
			// Tạo admin account
			if (userService.findByEmail("admin@example.com").isEmpty()) {
				User admin = new User();
				admin.setFullname("Admin");
				admin.setEmail("admin@example.com");
				admin.setPassword("admin123");
				admin.setPhone("0123456789");
				admin.setRole(Role.ROLE_ADMIN);
				userService.registerUser(admin);
				System.out.println("✅ Admin account created: admin@example.com / admin123");
			}

			// Tạo user account
			if (userService.findByEmail("user@example.com").isEmpty()) {
				User user = new User();
				user.setFullname("User Test");
				user.setEmail("user@example.com");
				user.setPassword("user123");
				user.setPhone("0987654321");
				user.setRole(Role.ROLE_USER);
				userService.registerUser(user);
				System.out.println("✅ User account created: user@example.com / user123");
			}
		};
	}
}

