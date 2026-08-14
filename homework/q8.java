abstract class HospitalStaff {

    String name;
    int employeeId;
    String department;

    HospitalStaff(String name, int employeeId, String department) {
        this.name = name;
        this.employeeId = employeeId;
        this.department = department;
    }

    abstract void performDuty();

    void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + employeeId);
        System.out.println("Department: " + department);
    }
}

class Doctor extends HospitalStaff {

    Doctor(String name, int id, String dept) {
        super(name, id, dept);
    }

    @Override
    void performDuty() {
        System.out.println("Doctor examines patients");
    }
}

class Nurse extends HospitalStaff {

    Nurse(String name, int id, String dept) {
        super(name, id, dept);
    }

    @Override
    void performDuty() {
        System.out.println("Nurse cares for patients");
    }
}

class Pharmacist extends HospitalStaff {

    Pharmacist(String name, int id, String dept) {
        super(name, id, dept);
    }

    @Override
    void performDuty() {
        System.out.println("Pharmacist provides medicines");
    }
}

public class q8 {
    public static void main(String[] args) {

        HospitalStaff s1 = new Doctor("Arun",101,"Cardiology");
        HospitalStaff s2 = new Nurse("Priya",102,"General");
        HospitalStaff s3 = new Pharmacist("Kumar",103,"Pharmacy");

        s1.performDuty();
        s2.performDuty();
        s3.performDuty();
    }
}