import java.util.ArrayList;
import java.util.Scanner;

class Patient {
    int id;
    String name;
    int age;
    String disease;
    boolean isAdmitted;

    Patient(int id, String name, int age, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.isAdmitted = true;
    }

    void showDetails() {
        String status = isAdmitted ? "Admitted" : "Discharged";
        System.out.println("ID: " + id + " | Name: " + name + " | Age: " + age + 
                           " | Issue: " + disease + " | Status: " + status);
    }
}

class Doctor {
    int id;
    String name;
    String specialization;

    Doctor(int id, String name, String specialization) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
    }

    void showDetails() {
        System.out.println("Dr. " + name + " (ID: " + id + ") - " + specialization);
    }
}

public class hospital {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Patient> patients = new ArrayList<>();
        ArrayList<Doctor> doctors = new ArrayList<>();

        // Pre-loading a couple of doctors so the list isn't empty
        doctors.add(new Doctor(101, "Arun Kumar", "Cardiologist"));
        doctors.add(new Doctor(102, "Priya Menon", "General Physician"));

        while (true) {
            System.out.println("\n--- Hospital Menu ---");
            System.out.println("1. Admit New Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Discharge Patient");
            System.out.println("4. View Doctors");
            System.out.println("5. Add Doctor");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Patient ID: ");
                int id = sc.nextInt();
                sc.nextLine(); // consume leftover newline

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Disease/Symptom: ");
                String disease = sc.nextLine();

                patients.add(new Patient(id, name, age, disease));
                System.out.println("Patient admitted successfully.");

            } else if (choice == 2) {
                if (patients.isEmpty()) {
                    System.out.println("No patients found.");
                } else {
                    System.out.println("\n--- Patient Records ---");
                    for (Patient p : patients) {
                        p.showDetails();
                    }
                }

            } else if (choice == 3) {
                System.out.print("Enter Patient ID to discharge: ");
                int searchId = sc.nextInt();
                boolean found = false;

                for (Patient p : patients) {
                    if (p.id == searchId) {
                        found = true;
                        if (p.isAdmitted) {
                            p.isAdmitted = false;
                            System.out.println(p.name + " has been discharged.");
                        } else {
                            System.out.println("Patient is already discharged.");
                        }
                        break;
                    }
                }

                if (!found) {
                    System.out.println("No patient found with ID " + searchId);
                }

            } else if (choice == 4) {
                System.out.println("\n--- Available Doctors ---");
                for (Doctor d : doctors) {
                    d.showDetails();
                }

            } else if (choice == 5) {
                System.out.print("Enter Doctor ID: ");
                int docId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Doctor Name: ");
                String docName = sc.nextLine();

                System.out.print("Enter Specialization: ");
                String spec = sc.nextLine();

                doctors.add(new Doctor(docId, docName, spec));
                System.out.println("Doctor added.");

            } else if (choice == 6) {
                System.out.println("Closing system...");
                break;

            } else {
                System.out.println("Invalid option. Try again.");
            }
        }

        sc.close();
    }
}

