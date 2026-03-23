package crud_app;


import crud_app.App.App;
import crud_app.App.AppRepository;
import crud_app.Dasboard.Dashboard;
import crud_app.Dasboard.DashboardRepository;
import crud_app.User.User;
import crud_app.User.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import java.util.HashSet;
import java.util.List;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	@Profile("dev")
	CommandLineRunner initDatabase(
			UserRepository userRepository,
			AppRepository appRepository,
			DashboardRepository dashboardRepository) {

		return args -> {
			System.out.println("--- Seeding Smart Device Mock Data ---");

			// 1. Create Global Apps
			App settings = App.builder().name("Settings").iconClass("fa-solid fa-gear").actionUrl("/settings").build();
			App weather = App.builder().name("Weather").iconClass("fa-solid fa-cloud-sun").actionUrl("/weather").build();
			App photos = App.builder().name("Photos").iconClass("fa-solid fa-image").actionUrl("/photos").build();
			App maps = App.builder().name("Maps").iconClass("fa-solid fa-map").actionUrl("/maps").build();

			appRepository.saveAll(List.of(settings, weather, photos, maps));

			// 2. Create User 1: John Doe
			User john = User.builder()
					.name("John Doe")
					.email("john.doe@example.com")
					.build();
			userRepository.save(john); // Save user first to generate ID

			// 3. Create Dashboard for John and link Apps
			Dashboard johnDash = Dashboard.builder()
					.title("John's Home")
					.user(john)
					.apps(new HashSet<>(List.of(settings, weather, photos))) // 3 Apps
					.build();
			dashboardRepository.save(johnDash);

			// 4. Create User 2: Jane Smith
			User jane = User.builder()
					.name("Jane Smith")
					.email("jane.smith@example.com")
					.build();
			userRepository.save(jane);

			// 5. Create Dashboard for Jane with different Apps
			Dashboard janeDash = Dashboard.builder()
					.title("Jane's Workspace")
					.user(jane)
					.apps(new HashSet<>(List.of(settings, maps))) // Different set
					.build();
			dashboardRepository.save(janeDash);

			System.out.println("--- Seeding Complete: Users and Dashboards linked ---");
		};
	}
}
