
abstract class Patient {

    final int patientId;
    String name;

    // Constructor
    Patient(int patientId, String name) {
        this.patientId = patientId;
        this.name = name;
    }

    // Common display method
    void displayDetails() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + name);
        System.out.println("Treatment Charge: Rs. " + calculateCharge());
    }

    // Abstract method
    abstract double calculateCharge();
}

// Inpatient class
class Inpatient extends Patient {

    double roomCharge;
    double treatmentCharge;

    Inpatient(int patientId, String name,
              double roomCharge, double treatmentCharge) {
        super(patientId, name);
        this.roomCharge = roomCharge;
        this.treatmentCharge = treatmentCharge;
    }

    @Override
    double calculateCharge() {
        return roomCharge + treatmentCharge;
    }
}

// Outpatient class
class Outpatient extends Patient {

    double consultationFee;
    double medicineFee;

    Outpatient(int patientId, String name,
               double consultationFee, double medicineFee) {
        super(patientId, name);
        this.consultationFee = consultationFee;
        this.medicineFee = medicineFee;
    }

    @Override
    double calculateCharge() {
        return consultationFee + medicineFee;
    }
}

// Main class
class HospitalPatientDemo {

    public static void main(String[] args) {

        Inpatient in = new Inpatient(101, "Arun", 2000, 3000);

        Outpatient out = new Outpatient(102, "Kumar", 500, 300);

        System.out.println("INPATIENT DETAILS");
        in.displayDetails();

        System.out.println();

        System.out.println("OUTPATIENT DETAILS");
        out.displayDetails();
    }
}
