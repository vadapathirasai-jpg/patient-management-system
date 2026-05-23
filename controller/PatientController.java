package controller;
import java.util.ArrayList;
import model.Patient;

public class PatientController {
    //Store's all records
    ArrayList <Patient> patients = new ArrayList<>();
    
    // Add patients
    public void addPatient(Patient patient){
         patients.add(patient);
         System.out.println("Added Successfully....");
    }
    
    public void viewPatients(){
        for(Patient p : patients){
            System.out.println("Patient ID : " + p.getId());
            System.out.println("Patient Name : " + p.getName());
            System.out.println("Patient Age : " + p.getAge());
            System.out.println("Patient disease : " + p.getDisease());
        }
        System.out.println("---------------------------");
    }

    public Patient searchPatient(int id){
        for(Patient p : patients){
            if(p.getId() == id){
            return p;
            }
        }
        return null;
    }

    public boolean updatePatient(int id, String disease){
        for(Patient p : patients){
            if(p.getId() == id){
                p.setDisease(disease);
                return true;
            }
        }
        return false;
    }

    public boolean deletePatient(int id){
        for(Patient p : patients){
            if(p.getId() == id){
                patients.remove(p);
                return true;
            }
        }
        return false;
    }



}
