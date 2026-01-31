package J2EE_CT2.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "J2EE_CT2.demo")
public class J2EeCt2Application {

	public static void main(String[] args) {
		SpringApplication.run(J2EeCt2Application.class, args);
	}

}
