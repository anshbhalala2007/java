class Staff {
    String name;
    int id;

    public Staff(String name, int id) {
        this.name = name;
        this.id = id;
        System.out.println("Staff constructor called for " + name);
    }

    void work() {
        System.out.println("staff working..........");
    }

    public void showDetails() {
        System.out.println("Name: " + name + ", ID: " + id);
    }
}
abstract class medicalstaff extends Staff{
    public medicalstaff(String name , int id)
    {
        super(name , id);
    }

    @Override
    abstract void work();
}

class Doctor extends medicalstaff {
    String specialization;

    public Doctor(String name, int id, String specialization) {
        super(name, id);
        this.specialization = specialization;
    }

    @Override
    void work() {
        System.out.println("Doctor " + name + " is treating patients in " + specialization + ".");
    }

    void prescribeMedicine() {
        System.out.println("Prescribing medicine...");
    }
}

class Nurse extends medicalstaff {
    public Nurse(String name, int id) {
        super(name, id);
    }

    @Override
    void work() {
        System.out.println("Nurse " + name + " is taking care of patients.");
    }

    void assistDoctor() {
        System.out.println("Assisting doctor...");
    }
}

class AdminStaff extends medicalstaff{
    public AdminStaff(String name, int id) {
        super(name, id);
    }

    @Override
    void work() {
        System.out.println("Admin Staff " + name + " is managing hospital records.");
    }

    void fileReports() {
        System.out.println("Filing reports...");
    }
}

class FinanceTeam extends medicalstaff{
    public FinanceTeam(String name, int id) {
        super(name, id);
    }

    @Override
    void work() {
        System.out.println("Finance Team " + name + " is managing financial records.");
    }

    void processSalary() {
        System.out.println("Processing salary...");
    }
}

public class HospitalManagementSystem {

    public static void main(String[] args) {

        System.out.println("=== Staff Details and Work ===");

        Staff s1 = new Doctor("Dr. Ram", 101, "Surgery");
        Staff s2 = new Nurse("Sita", 102);
        Staff s3 = new AdminStaff("Mr. Laxman", 103);

        s1.work();
        s2.work();
        s3.work();

        s1.showDetails();
        s2.showDetails();
        s3.showDetails();

        System.out.println("\n=== Downcasting ===");
        if (s1 instanceof Doctor) {
            Doctor d = (Doctor) s1;
            d.prescribeMedicine();
        }

        if (s2 instanceof Nurse) {
            Nurse n = (Nurse) s2;
            n.assistDoctor();
        }

        if (s3 instanceof AdminStaff) {
            AdminStaff n = (AdminStaff) s3;
            n.fileReports();
        }
  System.out.println("\n=== Finance Team ===");
        FinanceTeam finance = new FinanceTeam("Prince",101);
        finance.work();
        finance.processSalary();

        System.out.println("\n\n");
        System.out.println("24CE017-Kavya ");
    }
}
