/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.Student;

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
 * 
 */
public class StudentDAO {
    private Connection connection;
    public StudentDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    // create User
    public int create(Student student){
        try{
            String sql = "INSERT INTO students (cardID, NIM, name, studiProgram) VALUES(?,?,?,?)";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, student.getCardID());
            stmt.setString(2, student.getNim());
            stmt.setString(3, student.getName());
            stmt.setString(4, student.getStudyProgram());
            stmt.executeUpdate();
            return 1;
            
        }catch(SQLException e){
              return 0;
        }
        
    }
    private Student createStudentFromResultSet(ResultSet rs) throws SQLException{
    return new Student(
        rs.getString("cardID"),
        rs.getString("name"),
        rs.getString("NIM"),
        rs.getString("studiProgram")
    );
}
     // Select/read Users
    public List<Student> getStudent(){
    List<Student> students = new ArrayList<>();

    try{
        String sql = "SELECT * FROM students";
        PreparedStatement stmt = connection.prepareStatement(sql);

        ResultSet rs = stmt.executeQuery();

        while(rs.next()){
            students.add(createStudentFromResultSet(rs));
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return students;
}
    public Student getByNIM(String nim){
    try{
        String sql = "SELECT * FROM students WHERE NIM=?";
        PreparedStatement stmt = connection.prepareStatement(sql);
        stmt.setString(1, nim);

        ResultSet rs = stmt.executeQuery();

        if(rs.next()){
            return createStudentFromResultSet(rs);
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return null;
}
    // update student
    public int update(Student student, String nim){
        try{
            String sql = "UPDATE students SET cardID=?,  name=?, studiProgram=? WHERE NIM=?";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, student.getCardID());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getStudyProgram());
            stmt.setString(4, nim);
            stmt.executeUpdate();
            return 1;            
        }catch(SQLException e){
              return 0;
        }
        
    }
     // Delete User
    public int delete(String nim){
        try{
            String sql = "DELETE FROM students  WHERE NIM=?";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, nim);
            stmt.executeUpdate();
            return 1;
            
        }catch(SQLException e){
              //e.printStackTrace();
              return 0;
        }
        
    }
    public List<Student> search(String keyword){
    List<Student> students = new ArrayList<>();

    try{
        String sql =
            "SELECT * FROM students " +
            "WHERE NIM LIKE ? OR name LIKE ?";

        PreparedStatement stmt =
                connection.prepareStatement(sql);

        String search = "%" + keyword + "%";

        stmt.setString(1, search);
        stmt.setString(2, search);

        ResultSet rs = stmt.executeQuery();

        while(rs.next()){
            students.add(createStudentFromResultSet(rs));
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return students;
}
    
}