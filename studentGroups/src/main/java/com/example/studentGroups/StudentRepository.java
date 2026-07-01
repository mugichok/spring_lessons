package com.example.studentGroups;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
public class StudentRepository {

    private List<Student> list;

    public StudentRepository(){
        list = new ArrayList<>();
        list.add(new Student("Aleksey", "first"));
        list.add(new Student("Adrew", "first"));
        list.add(new Student("Alex", "first"));
        list.add(new Student("sergey", "second"));
        list.add(new Student("michailsergey", "second"));
        list.add(new Student("shenka", "second"));
        list.add(new Student("roma", "third"));
        list.add(new Student("genasergey", "third"));
        list.add(new Student("ardalion", "third"));
        list.add(new Student("gavrila", "third"));
    }

    public List<Student> getAll(){
        return List.copyOf(list);
    }

    public List<Student> getByName(String name){
        return list.stream()
                .filter(o -> o.getName().contains(name))
                .toList();
    }

    public Student getById(Long id){
        return list.stream()
                .filter(it->Objects.equals(it.getId(), id))
                .findFirst()
                .orElse(null);
    }

    public List<Student> getByGroup(String groupname){
        return list.stream()
                .filter(it->Objects.equals(it.getGroupName(), groupname))
                .toList();
    }

    public Student createNewStudent(Student student){
        list.add(student);
        return student;
    }

    public Student createStudent(String name, String groupName){
        Student st = new Student(name, groupName);
        return createNewStudent(st);
    }

    public boolean deleteStudent(long id){
        return list.remove(getById(id));
    }
}
