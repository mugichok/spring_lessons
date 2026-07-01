package spring.lessons.firstApp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfiguration {

    @Bean("myUserRepository")
    UserRepository myUserRepository(){
        return new UserRepository();
    }

    @Bean
    UserController userController(){
        return new UserController(myUserRepository());
    }
}
