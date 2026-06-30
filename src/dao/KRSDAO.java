/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.KRS;
import model.Student;
import model.Course;
import model.Lecturer;

import dao.StudentDAO;
import dao.CourseDAO;
import dao.LecturerDAO;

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
public class KRSDAO {
    private Connection connection;
    private StudentDAO studentDAO = new StudentDAO();
    private CourseDAO courseDAO = new CourseDAO();
    private LecturerDAO lecturerDAO = new LecturerDAO();
    public KRSDAO(){
       try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(LecturerDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
   }
    
    public int create(Student student, KRS krs){
        try{
            String sql = "INSERT INTO krs (Kode, NIM, NIDN, SMT, Skor, Grade) VALUES (?, ?, ?, ?, ?, ?)";
            
            PreparedStatement stmt = connection.prepareStatement(sql);
                
            stmt.setString(1, krs.getCourse().getCode());
            stmt.setString(2, student.getNim());
            stmt.setString(3, krs.getLecture().getNIDN());
            stmt.setInt(4, krs.getSemester());
            stmt.setDouble(5, krs.getScore());
            stmt.setString(6, krs.getGrade());
            stmt.executeUpdate(); return 1;
    }
        catch(SQLException e){
            e.printStackTrace();
            return 0;
    }
}
    public List<KRS> getKRS(){

    List<KRS> list = new ArrayList<>();
    
    try{
        String sql = "SELECT * FROM krs";
        PreparedStatement stmt = connection.prepareStatement(sql);

        ResultSet rs = stmt.executeQuery();

        while(rs.next()){

    String nidn = rs.getString("NIDN");
    Lecturer lecturer = lecturerDAO.getByNIDN(nidn);
    Course course = courseDAO.getByCode(rs.getString("Kode"));
    Student student = studentDAO.getByNIM(rs.getString("NIM"));

    KRS krs = new KRS(course, rs.getDouble("Skor"));
    krs.setStudent(student);
    krs.setLecture(lecturer);
    krs.setSemester(rs.getInt("SMT"));
    krs.setIdKRS(rs.getInt("idKRS"));

    list.add(krs);
}

    }catch(SQLException e){
        e.printStackTrace();
    }

    return list;
}

public int update(Student student, KRS krs){
    try{
        String sql = "UPDATE krs SET Kode=?, NIM=?, NIDN=?, SMT=?, Skor=?, Grade=? WHERE idKRS=?";
        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setString(1, krs.getCourse().getCode());
        stmt.setString(2, student.getNim());
        stmt.setString(3, krs.getLecture().getNIDN());
        stmt.setInt(4, krs.getSemester());
        stmt.setDouble(5, krs.getScore());
        stmt.setString(6, krs.getGrade());
        stmt.setInt(7, krs.getIdKRS());

        stmt.executeUpdate();
        return 1;

    }catch(SQLException e){
        return 0;
    }
}
     // Delete User
public int delete(int idKRS){
    try{
        String sql = "DELETE FROM krs WHERE idKRS=?";
        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, idKRS);

        stmt.executeUpdate();
        return 1;

    }catch(SQLException e){
        return 0;
    }
}
public List<KRS> search(String keyword){

    List<KRS> list = new ArrayList<>();

    try{

        String sql =
            "SELECT krs.* " +
            "FROM krs " +
            "JOIN students ON krs.NIM = students.NIM " +
            "JOIN matkul ON krs.Kode = matkul.Kode " +
            "WHERE students.name LIKE ? " +
            "OR students.NIM LIKE ? " +
            "OR matkul.NamaMK LIKE ?";

        PreparedStatement stmt = connection.prepareStatement(sql);

        String search = "%" + keyword + "%";

        stmt.setString(1, search);
        stmt.setString(2, search);
        stmt.setString(3, search);

        ResultSet rs = stmt.executeQuery();

        while(rs.next()){

            Course course = courseDAO.getByCode(rs.getString("Kode"));
            Student student = studentDAO.getByNIM(rs.getString("NIM"));
            Lecturer lecturer = lecturerDAO.getByNIDN(rs.getString("NIDN"));

            KRS krs = new KRS(course, rs.getDouble("Skor"));
            krs.setStudent(student);
            krs.setLecture(lecturer);
            krs.setSemester(rs.getInt("SMT"));
            krs.setIdKRS(rs.getInt("idKRS"));

            list.add(krs);
        }

    }catch(SQLException e){
        e.printStackTrace();
    }

    return list;
}
}
