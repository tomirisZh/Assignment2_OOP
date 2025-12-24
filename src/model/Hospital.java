package model;

import java.util.ArrayList;
import java.util.List;

public class Hospital {
    private String name;
    private List<Person> people = new ArrayList<>();

    public Hospital(String name) {
        this.name = name;
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public List<Person> getPeople() {
        return people;
    }
}