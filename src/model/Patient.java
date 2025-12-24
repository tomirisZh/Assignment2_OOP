package model;

public class Patient extends Person {
    private String diagnosis;

    public Patient(String id, String name, int age, String diagnosis) {
        super(id, name, age);
        this.diagnosis = diagnosis;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    @Override
    public String getRole() {
        return "Patient";
    }

    @Override
    public String toString() {
        return super.toString() + ", diagnosis=" + diagnosis;
    }
}