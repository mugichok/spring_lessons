package spring.lessons.firstApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
//@RequiredArgsConstructor lombock автоматически создаст конструктор для всех final полей, и, так как конструктор единственный, то он ещё и будет с аннотацией как autowired
public class UserController {
    //HTTP Hypertext Transfer protocol
    // GET POST PUT Patch Delete... запросы

    //REst
    // Get /users?nameLike='Igor'
    //Delete /users/{id}
    //Post /users/ {"id":"1", "name":"newName"} - создание ресурса на сервере
    //Put  /users/{id} {"id":"1", "name":"newName"} - изменение ресурса на сервере
    //patch - частичное изменение, позволяет добавить в тело запроса только те поля, которые нужно изменить

    // http://ip-address/users -> List<User>
    // http://ip-address/uesrs/1 -> User(1, igor)
    // http"//ip-address/users?name=Igor -> User(1,Igor)

//    @Autowired // используется reflection
    private UserRepository repository;

    @Autowired //не обязательно, если конструктор единственный
    public UserController(UserRepository repository){
        this.repository = repository;
    }

//    @Autowired
//    public void setRepository(UserRepository repository){
//        this.repository = repository;
//    } сеттер (обязательна аннотация)

    @GetMapping("/all")
    @ResponseBody
    public List<User> users(){
        return repository.getAll();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable long id){
        return repository.getById(id);
    }

    @GetMapping(value = "/test", produces = MediaType.TEXT_HTML_VALUE)
    public String test(){
        return """
                <h1>Title</h1>
                """;
    }

    @GetMapping
    public User getUserByName(@RequestParam String name){
        return repository.getByname(name);
    }

    @PutMapping("/users/{id}")
    public User updateuser(@PathVariable long id, @RequestBody User user){
        User existUser = repository.getById(id);
        if(existUser ==null){
            // нужно вернуть 404
            throw new IllegalArgumentException();
        }

        existUser.setName(user.getName());
        return existUser;
    }

}
