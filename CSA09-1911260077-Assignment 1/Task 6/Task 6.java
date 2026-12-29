class Patient {
    String patientId;
    String name;
    int age;

    Patient(String patientId, String name, int age) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
    }

    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
    }
}

class RegularPatient extends Patient {

    RegularPatient(String id, String name, int age) {
        super(id, name, age);
    }

    void showType() {
        System.out.println("Patient Type: Regular Patient");
    }
}

class EmergencyPatient extends Patient {

    EmergencyPatient(String id, String name, int age) {
        super(id, name, age);
    }

    void showType() {
        System.out.println("Patient Type: Emergency Patient");
    }
}

class SeniorPatient extends Patient {

    SeniorPatient(String id, String name, int age) {
        super(id, name, age);
    }

    void showType() {
        System.out.println("Patient Type: Senior Patient");
    }
}

public class Main {
    public static void main(String[] args) {

        RegularPatient p1 =
            new RegularPatient("P101", "Anu", 25);

        EmergencyPatient p2 =
            new EmergencyPatient("P102", "Ravi", 40);

        SeniorPatient p3 =
            new SeniorPatient("P103", "Meena", 65);

        System.out.println("--- Regular Patient ---");
        p1.displayDetails();
        p1.showType();

        System.out.println("\n--- Emergency Patient ---");
        p2.displayDetails();
        p2.showType();

        System.out.println("\n--- Senior Patient ---");
        p3.displayDetails();
        p3.showType();
    }
}
