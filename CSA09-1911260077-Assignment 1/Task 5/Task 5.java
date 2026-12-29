
class CentreCounter {

    private static int nextToken = 1;
    private static int registeredPatients = 0;

    public static synchronized int issueToken() {
        return nextToken++;
    }

    public static synchronized void patientRegistered() {
        registeredPatients++;
    }

    public static int getRegisteredPatients() {
        return registeredPatients;
    }
}

class Patient {
    String patientId;
    String name;

    Patient(String id, String name) {
        this.patientId = id;
        this.name = name;
    }

    void display() {
        System.out.println(patientId + " - " + name);
    }
}

public class Main {
    public static void main(String[] args) {

        Patient p1 = new Patient("P101", "Anu");
        Patient p2 = new Patient("P102", "Ravi");

        CentreCounter.patientRegistered();
        CentreCounter.patientRegistered();

        System.out.println("Patient Details:");
        p1.display();
        p2.display();

        System.out.println("Token 1: "
                + CentreCounter.issueToken());

        System.out.println("Token 2: "
                + CentreCounter.issueToken());

        System.out.println("Registered Patients: "
                + CentreCounter.getRegisteredPatients());

        // Object life cycle demonstration
        Patient p3 = new Patient("P103", "Meena");

        Patient anotherReference = p3;

        p3 = null;

        System.out.println("Object still accessible:");
        anotherReference.display();

        anotherReference = null;
    }
}
