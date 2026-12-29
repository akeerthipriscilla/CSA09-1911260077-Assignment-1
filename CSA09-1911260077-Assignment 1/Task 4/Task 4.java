import java.math.BigDecimal;
import java.time.LocalDateTime;

class Patient {
    String patientId;
    String name;
    int age;

    Patient(String id, String name) {
        this(id, name, 0);
    }

    Patient(String id, String name, int age) {
        this.patientId = id;
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Patient: " + name);
        System.out.println("Patient ID: " + patientId);
        System.out.println("Age: " + age);
    }
}

class Doctor {
    String doctorId;
    String specialization;
    BigDecimal fee;

    Doctor(String id, String specialization,
           BigDecimal fee) {
        this.doctorId = id;
        this.specialization = specialization;
        this.fee = fee;
    }
}

class Appointment {
    Patient patient;
    Doctor doctor;
    LocalDateTime dateTime;
    int tokenNo;

    Appointment(Patient patient, Doctor doctor,
                LocalDateTime dateTime, int tokenNo) {
        this.patient = patient;
        this.doctor = doctor;
        this.dateTime = dateTime;
        this.tokenNo = tokenNo;
    }

    void displayAppointment() {
        System.out.println("Appointment Token: " + tokenNo);
        System.out.println("Doctor: " + doctor.specialization);
        System.out.println("Date and Time: " + dateTime);
    }
}

class Bill {
    BigDecimal amount;
    boolean paid;

    Bill(BigDecimal amount) {
        this.amount = amount;
        this.paid = false;
    }

    void displayBill() {
        System.out.println("Bill Amount: " + amount);
        System.out.println("Paid: " + paid);
    }
}

public class Main {
    public static void main(String[] args) {

        Patient p1 = new Patient("P101", "Anu", 25);

        Doctor d1 = new Doctor(
            "D101",
            "General Medicine",
            new BigDecimal("300.00")
        );

        Appointment a1 = new Appointment(
            p1,
            d1,
            LocalDateTime.of(2027, 1, 5, 9, 30),
            1
        );

        Bill b1 = new Bill(new BigDecimal("300.00"));

        p1.display();
        a1.displayAppointment();
        b1.displayBill();
    }
}

