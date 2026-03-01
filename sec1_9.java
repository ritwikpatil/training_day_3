package day3;

abstract class Patient {
    int patientId;
    String name;
    Patient(int id, String name) { 
        this.patientId = id; this.name = name; 
    }
    abstract double calculateBill();
}

class InPatient extends Patient {
    int days;
    InPatient(int id, String name, int days) { 
        super(id, name); this.days = days; 
    }
    @Override double calculateBill() { 
        return days * 1000; 
    } 
}

class OutPatient extends Patient {
    OutPatient(int id, String name) { 
        super(id, name); 
    }
    @Override double calculateBill() { 
        return 500; 
    } 
}

public class sec1_9 {
    public static void main(String[] args) {
        Patient p = new InPatient(1, "Sam", 4);
        System.out.println("Patient: " + p.name + " Bill: $" + p.calculateBill());
    }
}
