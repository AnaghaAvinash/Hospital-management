package hospital.main;

import java.util.ArrayList;
import java.util.Scanner;

import hospital.patient.Patient;
import hospital.exception.HospitalException;
import hospital.billing.Billing;
import hospital.gui.HospitalGUI;

public class HospitalApp {

    public static ArrayList<Patient> patients = new ArrayList<>();
    public static boolean appointmentDone = false;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Launch GUI
        new HospitalGUI();

        while (true) {
            System.out.println("\n--- Hospital Menu ---");
            System.out.println("1. Enter Patient Details / Book Appointment");
            System.out.println("2. Pay Bill / Consultation");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Patient Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Patient Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Problem (e.g., Fracture, Fever): ");
                        String problem = sc.nextLine();

                        System.out.print("Does patient require admission? (yes/no): ");
                        String admissionStr = sc.nextLine();
                        boolean admission = admissionStr.equalsIgnoreCase("yes");

                        Patient p = new Patient(id, name, age, problem, admission);
                        p.displayDetails();

                        patients.add(p);
                        System.out.println("Now click the Book Appointment button in GUI to confirm.");
                        appointmentDone = false; // will be set true after GUI click

                    } catch (HospitalException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (Exception e) {
                        System.out.println("Invalid input. Try again.");
                        sc.nextLine(); // clear buffer
                    }
                    break;

                case 2:
                    if (!appointmentDone) {
                        System.out.println("Book appointment first via GUI!");
                        break;
                    }

                    if (patients.isEmpty()) {
                        System.out.println("No patients available. Enter patient details first.");
                        break;
                    }

                    // Show patient list
                    System.out.println("Select patient to pay bill:");
                    for (int i = 0; i < patients.size(); i++) {
                        System.out.println((i + 1) + ". " + patients.get(i).getName());
                    }
                    System.out.print("Enter choice: ");
                    int pChoice = sc.nextInt();
                    sc.nextLine();

                    if (pChoice < 1 || pChoice > patients.size()) {
                        System.out.println("Invalid patient choice.");
                        break;
                    }

                    Patient selectedPatient = patients.get(pChoice - 1);

                    try {
                        System.out.print("Enter Consultation Fee: ");
                        double consultationFee = sc.nextDouble();

                        double bedFee = 0;
                        if (selectedPatient.isAdmissionRequired()) {
                            System.out.print("Enter Bed / Hospitalization Fee: ");
                            bedFee = sc.nextDouble();
                        }

                        System.out.print("Enter Medicine Fee: ");
                        double medicineFee = sc.nextDouble();
                        sc.nextLine();

                        Billing bill = new Billing();
                        double total = bill.calculateBill(consultationFee, medicineFee + bedFee);

                        System.out.println("Total Bill for " + selectedPatient.getName() + ": " + total);

                    } catch (Exception ex) {
                        System.out.println("Invalid input for fees.");
                        sc.nextLine();
                    }

                    break;

                case 3:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
