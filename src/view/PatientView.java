package view;

import java.util.Scanner;
import model.Patient;

public class PatientView {

    Scanner sc = new Scanner(System.in);

     public Patient getPatientDetails(){

        System.out.print("Enter the patient name : " );
        String name = sc.next();

        System.out.print("Enter the patient ID : " );
        int id = sc.nextInt();

        System.out.print("Enter the patient Age : " );
        int age = sc.nextInt();

        System.out.print("Enter the patient disease : " );
        String disease = sc.next();

        return new Patient(id, name, age, disease);
     }

     public void showMenu(){
         System.out.println("\n===== Patient Management =====");
        System.out.println("1. Add Patient");
        System.out.println("2. View Patients");
        System.out.println("3. Search Patient");
        System.out.println("4. Update Patient");
        System.out.println("5. Delete Patient");
        System.out.println("6. Exit");
     }

}
