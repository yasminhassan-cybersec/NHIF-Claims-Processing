package level4;
import java.util.Scanner;

class Patient {
    String name;
    String policyNumber;
    
    Patient(String name, String policyNumber) {
        this.name = name;
        this.policyNumber = policyNumber;
    }
    
    double calculateClaim(double amount) {
        double payment = amount * 0.10;
        double claimAmount = amount - payment;
        return claimAmount;
    }
}

public class Nhif {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter patient name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter policy number: ");
        String policyNumber = scanner.nextLine();
        
        Patient patient = new Patient(name, policyNumber);
        
        System.out.print("Enter bill amount: ");
        double amount = scanner.nextDouble();
        double amountPaid = patient.calculateClaim(amount);
        
        System.out.println("Patient: " + patient.name);
        System.out.println("Policy Number: " + patient.policyNumber);
        System.out.println("NHIF will pay: " + amountPaid);
        
        scanner.close();
    }
}
