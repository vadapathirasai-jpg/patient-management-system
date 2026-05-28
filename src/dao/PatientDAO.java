package dao;

import database.DBConnection;
import model.Patient;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class PatientDAO {

    public void addPatient(Patient patient) {

        try {

            Connection conn = DBConnection.getConnection();

            Statement st = conn.createStatement();

            String query =
                    "INSERT INTO patient(id, name, age, disease) VALUES ( "+patient.getId() +",'"
                            + patient.getName() + "', "
                            + patient.getAge() + ", '"
                            + patient.getDisease() + "')";

            int rows = st.executeUpdate(query);

            if (rows > 0) {

                System.out.println("Patient Added Successfully!");

            } else {

                System.out.println("Failed to Add Patient");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

    }

     public void viewPatients(){
            try{
                Connection conn = DBConnection.getConnection();
                Statement st = conn.createStatement();
                 String query = "SELECT * FROM Patient ";

                 ResultSet rs = st.executeQuery(query);

                 while(rs.next()){
                    System.out.println("Patient Id : " + rs.getInt("id"));
                    System.out.println("Patient Name : " + rs.getString("name"));
                    System.out.println("Patient's Age : " + rs.getInt("age"));
                    System.out.println("Patient's disease : " + rs.getString("disease"));

                    System.out.println("-----------------------------------");
                 }

            }catch( Exception e){

        e.printStackTrace();
            }
        }





         public Patient searcPatient(int id){
           try{
             Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();

            String query = "SELECT * FROM Patient WHERE id = " + id + ";";
            ResultSet rs = st.executeQuery(query);

            if(rs.next()){
                return new Patient(
                      rs.getInt("id"),
                      rs.getString("name"),
                      rs.getInt("age"),
                      rs.getString("disease")
                );
            }

           } catch(Exception e){
            e.printStackTrace();
           }
           return null;
        }



        public boolean updatePatient(int id, String disease){
            try{
           
                Connection conn = DBConnection.getConnection();
                Statement st = conn.createStatement();
                String query ="UPDATE patient SET disease = '" + disease + "' WHERE id = " + id +" ;";

                int rows = st.executeUpdate(query);

                return rows > 0;
                
            }catch(Exception e){
                e.printStackTrace();
            }
            return false;
        } 


        public boolean deletePatient(int id){
            try{
                Connection conn = DBConnection.getConnection();
                Statement st = conn.createStatement();

                String query = "DELETE FROM Patient WHERE id = " + id ;

                int rows= st.executeUpdate(query);
                return rows > 0;
                
            }
            catch(Exception e){
                e.printStackTrace();
            }
            return false;
        }




       
}
