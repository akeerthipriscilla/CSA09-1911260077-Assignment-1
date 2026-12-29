
import java.math.BigDecimal;

abstract class Patient {
    protected String patientId;
    protected String name;
    protected int age;

    Patient(String id, String name, int age) {
        this.patientId = id;
        this.name = name;
        this.age = age;
    }

    abstract int calculatePriority();
}

interface Notifiable {
    void sendNotification(String message);

    default void sendBookingConfirmation() {
        sendNotification("Your appointment is confirmed.");
    }
}

interface Payable {
    BigDecimal getAmountDue();

    default boolean isPaymentRequired() {
        return getAmountDue().signum() > 0;
    }

    static String paymentHelp() {
        return "Accepted methods: cash or approved digital payment.";
    }
}

class PatientAccount extends Patient
        implements Notifiable, Payable {

    private BigDecimal amountDue;

    PatientAccount(String id, String name, int age,
                   BigDecimal amountDue) {
        super(id, name, age);
        this.amountDue = amountDue;
    }

    @Override
    int calculatePriority() {
        return 1;
    }

    @Override
    public void sendNotification(String message) {
        System.out.println(patientId + ": " + message);
    }

    @Override
    public BigDecimal getAmountDue() {
        return amountDue;
    }
}

public class Main {
    public static void main(String[] args) {

        PatientAccount patient = new PatientAccount(
            "P101",
            "Anu",
            25,
            new BigDecimal("500.00")
        );

        System.out.println("Patient ID: " + patient.patientId);
        System.out.println("Patient Name: " + patient.name);

        System.out.println("Priority: "
                + patient.calculatePriority());

        patient.sendBookingConfirmation();

        System.out.println("Amount Due: "
                + patient.getAmountDue());

        System.out.println("Payment Required: "
                + patient.isPaymentRequired());

        System.out.println(Payable.paymentHelp());
    }
}
