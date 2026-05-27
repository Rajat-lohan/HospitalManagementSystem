import java.util.ArrayList;

class Hospital {
    ArrayList<Patient> patients = new ArrayList<>();
    ArrayList<Doctor> doctors = new ArrayList<>();
    ArrayList<Appointment> appointments = new ArrayList<>();

    public void addPatient(Patient patient) {
        patients.add(patient);
        System.out.println("Patient Added Successfully!");
    }

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
        System.out.println("Doctor Added Successfully!");
    }

    public void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No Patients Found!");
        } else {
            for (Patient p : patients) {
                p.display();
            }
        }
    }

    public void viewDoctors() {
        if (doctors.isEmpty()) {
            System.out.println("No Doctors Found!");
        } else {
            for (Doctor d : doctors) {
                d.display();
            }
        }
    }

    public Patient searchPatient(int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public Doctor searchDoctor(int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    public void bookAppointment(Patient patient, Doctor doctor, String date) {
        Appointment appointment = new Appointment(patient, doctor, date);
        appointments.add(appointment);
        System.out.println("Appointment Booked Successfully!");
    }

    public void viewAppointments() {
        if (appointments.isEmpty()) {
            System.out.println("No Appointments Found!");
        } else {
            for (Appointment a : appointments) {
                a.displayAppointment();
            }
        }
    }
}