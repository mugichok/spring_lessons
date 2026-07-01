package spring.lessons.firstApp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
@Primary
public class UserRepository {

    private final List<User> users;

    public UserRepository(){
        this.users = new ArrayList<>();
        users.add(new User("Igor"));
        users.add(new User("user1"));
        users.add(new User("user2"));
        users.add(new User("user3"));
        users.add(new User("user4"));
    }

    public List<User> getAll(){
        return List.copyOf(users);
    }

    public User getByname(String name){
        return users.stream()
                .filter(it -> Objects.equals(it.getName(), name))
                .findFirst()
                .orElse(null);
    }

    public User getById(long id){
        return users.stream()
                .filter(it -> Objects.equals(it.getId(), id))
                .findFirst()
                .orElse(null);
    }
}
