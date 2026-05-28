package controller;
import model.Patient;
import dao.PatientDAO;

public class PatientController {

    PatientDAO patients = new PatientDAO();
    
    // Add patients
    public void addPatient(Patient patient){
        patients.addPatient(patient);
        System.out.println("Added Successfully....");
    }
    
    public void viewPatients(){
        patients.viewPatients();
    }

    public Patient searchPatient(int id){
        return patients.searcPatient(id);
    }

    public boolean updatePatient(int id, String disease){
       
        return patients.updatePatient(id, disease);
    }

    public boolean deletePatient(int id){
      
        return patients.deletePatient(id);
    }



}
