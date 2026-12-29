import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {

        String patientId = "P101";
        int age = 25;
        LocalDateTime appointmentTime =
                LocalDateTime.of(2027, 1, 5, 9, 30);
        int tokenNumber = 101;
        BigDecimal consultationFee =
                new BigDecimal("300.00");
        boolean paymentStatus = false;

        String[] doctors = {
            "Dr. Kumar",
            "Dr. Priya",
            "Dr. Arun"
        };

        // Jagged array: waiting patients for each doctor
        String[][] waitingList = {
            {"Anu", "Ravi"},
            {"Kiran"},
            {"Meena", "John", "Raja"}
        };

        System.out.println("Patient ID: " + patientId);
        System.out.println("Age: " + age);
        System.out.println("Appointment: " + appointmentTime);
        System.out.println("Token Number: " + tokenNumber);
        System.out.println("Consultation Fee: " + consultationFee);
        System.out.println("Payment Status: " + paymentStatus);

        System.out.println("\nDoctor Waiting Lists:");

        for (int i = 0; i < doctors.length; i++) {
            System.out.println(doctors[i] + ":");

            for (int j = 0; j < waitingList[i].length; j++) {
                System.out.println(waitingList[i][j]);
            }
        }
    }
}

