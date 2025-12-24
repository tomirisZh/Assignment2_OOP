import model.*;
import service.HospitalService;

public class Main {
    public static void main(String[] args) {

        Hospital hospital = new Hospital("City Hospital");

        Person p1 = new Patient("P1", "Alice", 30, "Flu");
        Person p2 = new Patient("P2", "Bob", 45, "Diabetes");
        Person d1 = new MedicalProfessional("D1", "Dr. Smith", 50, "Cardiology");

        hospital.addPerson(p1);
        hospital.addPerson(p2);
        hospital.addPerson(d1);

        System.out.println("All people:");
        hospital.getPeople().forEach(System.out::println);

        System.out.println("\nSearch by ID:");
        System.out.println(HospitalService.findById(hospital.getPeople(), "P1"));

        System.out.println("\nPatients only:");
        HospitalService.getPatients(hospital.getPeople()).forEach(System.out::println);

        System.out.println("\nSorted by age:");
        HospitalService.sortByAge(hospital.getPeople()).forEach(System.out::println);
    }
}