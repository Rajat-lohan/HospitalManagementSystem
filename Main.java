import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hospital hospital = new Hospital();

        int choice;

        do {
            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Add Doctor");
            System.out.println("4. View Doctors");
            System.out.println("5. Book Appointment");
            System.out.println("6. View Appointments");
            System.out.println("7. Search Patient");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    int pid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Patient Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int page = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();

                    Patient patient = new Patient(pid, pname, page, disease);
                    hospital.addPatient(patient);
                    break;

                case 2:
                    hospital.viewPatients();
                    break;

                case 3:
                    System.out.print("Enter Doctor ID: ");
                    int did = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Doctor Name: ");
                    String dname = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int dage = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Specialization: ");
                    String specialization = sc.nextLine();

                    Doctor doctor = new Doctor(did, dname, dage, specialization);
                    hospital.addDoctor(doctor);
                    break;

                case 4:
                    hospital.viewDoctors();
                    break;

                case 5:
                    System.out.print("Enter Patient ID: ");
                    int patientId = sc.nextInt();

                    System.out.print("Enter Doctor ID: ");
                    int doctorId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Appointment Date: ");
                    String date = sc.nextLine();

                    Patient p = hospital.searchPatient(patientId);
                    Doctor d = hospital.searchDoctor(doctorId);

                    if (p != null && d != null) {
                        hospital.bookAppointment(p, d, date);
                    } else {
                        System.out.println("Invalid Patient or Doctor ID!");
                    }
                    break;

                case 6:
                    hospital.viewAppointments();
                    break;

                case 7:
                    System.out.print("Enter Patient ID to Search: ");
                    int searchId = sc.nextInt();

                    Patient found = hospital.searchPatient(searchId);

                    if (found != null) {
                        found.display();
                    } else {
                        System.out.println("Patient Not Found!");
                    }
                    break;

                case 8:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}