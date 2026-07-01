package spring.lessons.firstApp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FistAppApplication {

	public static void main(String[] args) {

		org.springframework.context.ApplicationContext context = SpringApplication.run(FistAppApplication.class, args);

		UserRepository userRepository = (UserRepository) context.getBean("myUserRepository");

		UserRepository userRepository1 = context.getBean(UserRepository.class);
		UserRepository userRepository2 = context.getBean(UserRepository.class);
		UserRepository userRepository3 = context.getBean(UserRepository.class);

		System.out.println(userRepository1 == userRepository);
		System.out.println(userRepository1 == userRepository2);
	}

}
