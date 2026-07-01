package com.example.studentGroups;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repository;

    @GetMapping(path = "/all")
    public List<Student> getAll(){
        return List.copyOf(repository.getAll());
    }

    @GetMapping("/{id}")
    public Student getById(@PathVariable long id){
        return repository.getById(id);
    }

    @GetMapping
    public List<Student> getByName(@RequestParam("name") String name){
        return repository.getByName(name);
    }

    @GetMapping("group")
    public List<Student> getStudentsByGroup(@RequestParam("group") String groupName){
        return repository.getByGroup(groupName);
    }

    @PostMapping(value = "/create")
    public Student createNewStudent(@RequestBody Student student){
        return repository.createNewStudent(student);
    }

    @DeleteMapping("/delete/{id}")
    public boolean deleteStudent(@PathVariable long id){
        if(repository.getById(id) != null){
            return repository.deleteStudent(id);
        }
        return false;
    }
}
