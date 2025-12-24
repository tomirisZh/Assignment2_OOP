package service;

import model.Patient;
import model.Person;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class HospitalService {

    public static List<Patient> getPatients(List<Person> people) {
        return people.stream()
                .filter(p -> p instanceof Patient)
                .map(p -> (Patient) p)
                .collect(Collectors.toList());
    }

    public static Person findById(List<Person> people, String id) {
        return people.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static List<Person> sortByAge(List<Person> people) {
        return people.stream()
                .sorted(Comparator.comparingInt(Person::getAge))
                .collect(Collectors.toList());
    }
}

