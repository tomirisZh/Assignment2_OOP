package model;

public class MedicalProfessional extends Person {
    private String specialization;

    public MedicalProfessional(String id, String name, int age, String specialization) {
        super(id, name, age);
        this.specialization = specialization;
    }

    public String getSpecialization() {
        return specialization;
    }

    @Override
    public String getRole() {
        return "Medical Professional";
    }

    @Override
    public String toString() {
        return super.toString() + ", specialization=" + specialization;
    }
}