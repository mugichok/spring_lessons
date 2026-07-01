package com.example.studentGroups;

import lombok.Data;

@Data
@
public class Student {
    private final long id;
    private String name;
    private String groupName;
    private static long idCounter = 1L;

    public Student(String name, String groupName) {
        this.id = idCounter++;
        this.name = name;
        this.groupName = groupName;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    @Override
    public String toString() {
        return "" + id + " " + name + " " + groupName;
    }
}