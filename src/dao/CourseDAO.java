/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.Course;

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
public class CourseDAO {
   private Connection connection;
   public CourseDAO(){
       try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(CourseDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
   }
   public int create(Course course){
        try{
            String sql = "INSERT INTO matkul (Kode, SKS, Semester, NamaMK) VALUES(?,?,?,?)";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, course.getCode());
            stmt.setInt(2, course.getSks());
            stmt.setInt(3, course.getSmester());
            stmt.setString(4, course.getCoursename());
            stmt.executeUpdate();
            return 1;
            
        }catch(SQLException e){
              return 0;
        }
        
    }
   public Course getByCode(String code){
    try{
        String sql = "SELECT * FROM matkul WHERE Kode=?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, code);

        ResultSet rs = stmt.executeQuery();

        if(rs.next()){
            return new Course(
                rs.getString("Kode"),
                rs.getInt("SKS"),
                rs.getInt("Semester"),
                rs.getString("NamaMK")
            );
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return null;
}
     // Select/read Users
    public List<Course> getMatkul(){
        List<Course> matkul = new ArrayList<>();
        
        try{
            String sql = "SELECT * FROM matkul";
            PreparedStatement stmt =connection.prepareStatement(sql);
            
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                int id = rs.getInt("idMatkul");
                String Code = rs.getString("Kode");
                int SKS = rs.getInt("SKS");
                int Semester = rs.getInt("Semester");
                String NamaMK = rs.getString("NamaMK");
                
                matkul.add(new Course(Code, SKS, Semester, NamaMK));
                
            }
            
        }catch(SQLException e){
            e.printStackTrace();
        }
        return matkul;
    }
    // update student
    public int update(Course course, String Code){
        try{
            String sql = "UPDATE matkul SET NamaMK=?,  SKS=?, Semester=? WHERE Kode=?";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, course.getCoursename());
            stmt.setInt(2, course.getSks());
            stmt.setInt(3, course.getSmester());
            stmt.setString(4, Code);
            stmt.executeUpdate();
            return 1;            
        }catch(SQLException e){
              return 0;
        }
        
    }
     // Delete User
    public int delete(String code){
        try{
            String sql = "DELETE FROM matkul  WHERE Kode=?";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, code);
            stmt.executeUpdate();
            return 1;
            
        }catch(SQLException e){
              //e.printStackTrace();
              return 0;
        }
        
    }
    public List<Course> search(String keyword){

    List<Course> courses = new ArrayList<>();

    try{

        String sql =
            "SELECT * FROM matkul " +
            "WHERE Kode LIKE ? OR NamaMK LIKE ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        String search = "%" + keyword + "%";

        stmt.setString(1, search);
        stmt.setString(2, search);

        ResultSet rs = stmt.executeQuery();

        while(rs.next()){

            courses.add(new Course(
                rs.getString("Kode"),
                rs.getInt("SKS"),
                rs.getInt("Semester"),
                rs.getString("NamaMK")
            ));

        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return courses;
}
}
