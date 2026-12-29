import java.math.BigDecimal;

public class Patient {
 private final String patientId;
 private String name;
 private int age;
 public Patient(String patientId, String name, int age) {
 if (patientId == null || patientId.isBlank())
 throw new IllegalArgumentException("Patient ID cannot be blank");
 if (name == null || name.isBlank())
 throw new IllegalArgumentException("Name cannot be blank");
 if (age < 0 || age > 120)
 throw new IllegalArgumentException("Age must be 0 to 120");
 this.patientId = patientId;
 this.name = name;
 this.age = age;
 }
 public String getPatientId() { return patientId; }
 public String getName() { return name; }
 public int getAge() { return age; }
 public void updateAge(int newAge) {
 if (newAge < 0 || newAge > 120)
 throw new IllegalArgumentException("Invalid age");
 this.age = newAge;
 }
}
