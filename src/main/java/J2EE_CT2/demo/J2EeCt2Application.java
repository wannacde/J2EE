package J2EE_CT2.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
@ComponentScan(basePackages = "J2EE_CT2.demo")
public class J2EeCt2Application {

	public static void main(String[] args) {
		SpringApplication.run(J2EeCt2Application.class, args);
	}

	@EventListener(ApplicationReadyEvent.class)
	public void onApplicationReady() {
		System.out.println("\n=== APPLICATION READY ===");
		System.out.println("Visit: http://localhost:8080");
		System.out.println("========================\n");
	}

	@Controller
	public static class HomeController {
		@GetMapping("/")
		public String home() {
			return "redirect:/products";
		}
	}
}
