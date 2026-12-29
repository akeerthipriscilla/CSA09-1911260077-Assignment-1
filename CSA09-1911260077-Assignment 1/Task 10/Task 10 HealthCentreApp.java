import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
enum PatientType { WALK_IN, APPOINTMENT, EMERGENCY }
enum PaymentStatus { UNPAID, PAID }
enum ConsultationType { IN_PERSON, TELECONSULTATION }
class Patient {
 final String id, name;
 final int age;
 final PatientType type;
 final boolean subsidyEligible;
 Patient(String id, String name, int age, PatientType type,
 boolean subsidyEligible) {
 if (id == null || id.isBlank() || name == null || name.isBlank())
 throw new IllegalArgumentException("ID and name are required");
 if (age < 0 || age > 120) throw new IllegalArgumentException("Invalid age");
 this.id=id; this.name=name; this.age=age;
 this.type=type; this.subsidyEligible=subsidyEligible;
 }
 int priority() {
 if (type == PatientType.EMERGENCY) return 3;
 if (age >= 60) return 2;
 return 1;
 }
}
class Doctor {
 final String id, name, specialisation;
 final BigDecimal fee;
 final Set<LocalDateTime> booked = new HashSet<>();
 Doctor(String id, String name, String specialisation, BigDecimal fee) {
 if (fee == null || fee.signum() < 0)
 throw new IllegalArgumentException("Invalid fee");
 this.id=id; this.name=name; this.specialisation=specialisation; this.fee=fee;
 }
 boolean book(LocalDateTime time) {
 return booked.add(time); // false if already booked
 }
}
class Appointment {
 final Patient patient;
 final Doctor doctor;
 final LocalDateTime time;
 final int token;
 final ConsultationType consultationType;
 Appointment(Patient p, Doctor d, LocalDateTime t, int token,
             ConsultationType consultationType) {
       if (p == null || d == null || t == null || token <= 0)
           throw new IllegalArgumentException("Invalid appointment");
       this.patient=p; this.doctor=d; this.time=t;
       this.token=token; this.consultationType=consultationType;
             }
}
class Bill {
    final BigDecimal baseFee, subsidy, total;
 final PaymentStatus status;
 Bill(BigDecimal baseFee, BigDecimal subsidy) {
 this.baseFee=baseFee;
 this.subsidy=subsidy;
 this.total=baseFee.subtract(subsidy).max(BigDecimal.ZERO);
 this.status=PaymentStatus.UNPAID;
 }
}
public class HealthCentreApp {
 static int nextToken = 1;
 static List<Patient> patients = new ArrayList<>();
 static List<Appointment> appointments = new ArrayList<>();
 static List<Patient> waiting = new ArrayList<>();
 static void register(Patient p) {
 for (Patient old : patients)
 if (old.id.equals(p.id)) throw new IllegalArgumentException("Duplicate patient ID");
 patients.add(p);
 }
 static Appointment book(Patient p, Doctor d, LocalDateTime time,
 ConsultationType type) {
 if (!patients.contains(p)) throw new IllegalArgumentException("Register patient first");
 if (!d.book(time)) throw new IllegalArgumentException("Slot already booked");
 Appointment a = new Appointment(p, d, time, nextToken++, type);
 appointments.add(a);
 waiting.add(p);
 return a;
 }
 static Patient nextPatient() {
 if (waiting.isEmpty()) return null;
 Patient selected = Collections.max(
 waiting, Comparator.comparingInt(Patient::priority));
 waiting.remove(selected);
 return selected;
 }
 static Bill generateBill(Appointment a) {
 BigDecimal subsidy = a.patient.subsidyEligible
 ? new BigDecimal("50.00") : BigDecimal.ZERO;
 return new Bill(a.doctor.fee, subsidy);
 }
 public static void main(String[] args) {
 Patient p = new Patient("P1001", "Anu", 68,
 PatientType.APPOINTMENT, true);
 Doctor d = new Doctor("D101", "Dr Rao", "General Medicine",
 new BigDecimal("300.00"));
 register(p);
 Appointment a = book(p, d, LocalDateTime.of(2027,1,5,10,0),
 ConsultationType.TELECONSULTATION);
 Patient next = nextPatient();
 Bill bill = generateBill(a);
 System.out.println("Token: " + a.token);
 System.out.println("Consultation: " + a.consultationType);
 System.out.println("Next patient: " + next.name);
 System.out.println("Amount payable: Rs. " + bill.total);
 }
}
 