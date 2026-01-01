package hospital.patient;

import hospital.person.Person;
import hospital.exception.HospitalException;

public class Patient extends Person {

    private String problem;
    private boolean admissionRequired;

    public Patient(int id, String name, int age, String problem, boolean admissionRequired) throws HospitalException {
        super(id, name, age);
        if (age <= 0) {
            throw new HospitalException("Invalid age!");
        }
        this.problem = problem;
        this.admissionRequired = admissionRequired;
    }

    public boolean isAdmissionRequired() {
        return admissionRequired;
    }

    public String getProblem() {
        return problem;
    }

    public void displayDetails() {
        System.out.println("\n--- Patient Details ---");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Problem: " + problem);
        System.out.println("Admission Required: " + (admissionRequired ? "Yes" : "No"));
    }
}
