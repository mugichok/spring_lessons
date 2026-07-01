package spring.lessons.firstApp;

import lombok.Data;


public class User {
    private final long id;
    private String name;
    private static long idCounter = 1L;


    public User( String name) {
        this.id = idCounter++;
        this.name = name;
    }

    public long getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    @Override
    public String toString() {
        return String.format("id: %d, name: %s", idCounter, name);
    }
}
