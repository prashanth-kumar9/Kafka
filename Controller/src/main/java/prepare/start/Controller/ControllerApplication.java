package prepare.start.Controller;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import prepare.start.Controller.Entity.Employee;
//import org.springframework.kafka.core.KafkaTemplate;

@SpringBootApplication
public class ControllerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ControllerApplication.class, args);
	}
//	@Autowired
//	private Employee emp;
//	
	@Bean
	public CommandLineRunner commandLineRunner (Employee emp) {
		return runner -> {
			System.out.println("Hello World");
			
			setting_data();
			//print_json(emp);
		};
	}


	private void print_json(Employee emp) {
		
		System.out.println(emp.toString());
	}


	private void setting_data() {
		
		Employee emp1= new Employee("101", "prashath", "cs");
		print_json(emp1);
		
	}
}
