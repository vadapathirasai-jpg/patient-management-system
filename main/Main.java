package main;

import java.util.Scanner;

import controller.PatientController;
import model.Patient;
import view.PatientView;



public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        PatientController controller = new PatientController();
        PatientView view = new PatientView();
        int choice;
        do{
      
         view.showMenu();
         System.out.print("Enter the choice : ");
         choice = sc.nextInt();

          switch (choice) {
            case 1:
               Patient p = view.getPatientDetails();
               controller.addPatient(p);
                break;


            case 2:
            controller.viewPatients();
                break;


            case 3:
            System.out.print("Enter the Patient : ");
            int searchId = sc.nextInt();
            Patient pa = controller.searchPatient(searchId);
            if(pa != null){
                System.out.println("Name of patient : " + pa.getName());
                System.out.println("Age of patient : " + pa.getAge());
            }
            else
            {
                System.out.println("Patient not found....");
            }
                break;


            case 4:
                System.out.print("Enter the id of the patient to be Updated : ");
                int updateId = sc.nextInt();
                System.out.print("Enter the disease : ");
                String disease = sc.next();
                boolean updated = controller.updatePatient(updateId, disease);

                if(updated == true){
                    System.out.print("Updated Successfully...");
                }
                else
                {
                     System.out.print("Not Updated...");
                }
                break;
            case 5:
               System.out.println("Enter the Patient Id");
               int deleteId = sc.nextInt();
                boolean deleted = controller.deletePatient(deleteId);
                if(deleted == true){
                    System.out.println("Deleted Successfully......");
                }
                else
                {
                      System.out.println("Deletion failed......");
                }

                break;
            case 6:
                System.out.println("Exit..");
                break;
          }

        }while(choice != 6);


       sc.close();
    }
}
