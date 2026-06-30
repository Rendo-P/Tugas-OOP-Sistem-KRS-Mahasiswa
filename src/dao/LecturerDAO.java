/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.Lecturer;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import config.DBConnection;
/**
 *
 * @author Pongo
 */
public class LecturerDAO {
   private Connection connection;
   public LecturerDAO(){
       try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(LecturerDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
   }
   public int create(Lecturer lecture){
        try{
            String sql = "INSERT INTO lecturer (NIK, NIDN, Nama, Expertise) VALUES(?,?,?,?)";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, lecture.getidCard());
            stmt.setString(2, lecture.getNIDN());
            stmt.setString(3, lecture.getName());
            stmt.setString(4, lecture.getExpertise());
            stmt.executeUpdate();
            return 1;
            
        }catch(SQLException e){
              return 0;
        }
        
    }
   public Lecturer getByNIDN(String nidn){
    try{
        String sql = "SELECT * FROM lecturer WHERE NIDN=?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, nidn);

        ResultSet rs = stmt.executeQuery();

        if(rs.next()){
            return new Lecturer(
                rs.getString("NIK"),
                rs.getString("Nama"),
                rs.getString("NIDN"),
                rs.getString("Expertise")
            );
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return null;
}
     // Select/read Users
    public List<Lecturer> getLecturer(){
        List<Lecturer> lecturer = new ArrayList<>();
        
        try{
            String sql = "SELECT * FROM lecturer";
            PreparedStatement stmt =connection.prepareStatement(sql);
            
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                int id = rs.getInt("idLecturer");
                String NIK = rs.getString("NIK");
                String NIDN = rs.getString("NIDN");
                String Nama = rs.getString("Nama");
                String Expertise = rs.getString("Expertise");
                
                lecturer.add(new Lecturer(NIK,Nama,NIDN,Expertise));
                
            }
            
        }catch(SQLException e){
            e.printStackTrace();
        }
        return lecturer;
    }
    // update
    public int update(Lecturer lecturer, String NIDN){
        try{
            String sql = "UPDATE lecturer SET NIK=?,  Nama=?, Expertise=? WHERE NIDN=?";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, lecturer.getidCard());
            stmt.setString(2, lecturer.getName());
            stmt.setString(3, lecturer.getExpertise());
            stmt.setString(4, NIDN);
            stmt.executeUpdate();
            return 1;            
        }catch(SQLException e){
              return 0;
        }
        
    }
     // Delete User
    public int delete(String NIDN){
        try{
            String sql = "DELETE FROM lecturer  WHERE NIDN=?";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, NIDN);
            stmt.executeUpdate();
            return 1;
            
        }catch(SQLException e){
              //e.printStackTrace();
              return 0;
        }
        
    }
    public List<Lecturer> search(String keyword){

    List<Lecturer> lecturers = new ArrayList<>();

    try{

        String sql =
            "SELECT * FROM lecturer " +
            "WHERE NIDN LIKE ? OR Nama LIKE ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        String search = "%" + keyword + "%";

        stmt.setString(1, search);
        stmt.setString(2, search);

        ResultSet rs = stmt.executeQuery();

        while(rs.next()){

            lecturers.add(new Lecturer(
                rs.getString("NIK"),
                rs.getString("NIDN"),
                rs.getString("Nama"),
                rs.getString("Expertise")
            ));

        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return lecturers;
}
}
