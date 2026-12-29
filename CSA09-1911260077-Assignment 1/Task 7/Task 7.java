
abstract class Patient {
    abstract int calculatePriority();

    // Method overloading
    void display() {
        System.out.println("Patient details");
    }

    void display(String name) {
        System.out.println("Patient Name: " + name);
    }
}

class WalkInPatient extends Patient {
    @Override
    int calculatePriority() {
        return 1;
    }
}

class EmergencyPatient extends Patient {
    @Override
    int calculatePriority() {
        return 3;
    }
}

class AppointmentPatient extends Patient {
    @Override
    int calculatePriority() {
        return 1;
    }
}

public class Main {
    public static void main(String[] args) {

        Patient[] queue = {
            new WalkInPatient(),
            new EmergencyPatient(),
            new AppointmentPatient()
        };

        System.out.println("Patient Queue Priorities:");

        for (Patient patient : queue) {
            System.out.println(patient.calculatePriority());
        }

        Patient p = new WalkInPatient();

        p.display();
        p.display("Anu");
    }
}
