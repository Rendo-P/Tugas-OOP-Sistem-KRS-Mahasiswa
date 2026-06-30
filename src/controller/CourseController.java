/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;
import model.Course;
import dao.CourseDAO;

/**
 *
 * @author Pongo
 */
public class CourseController {
     private CourseDAO courseDAO = new CourseDAO();

    public int create(Course course) {
        //logic adalah cek apakah user sudah login atau belum
        return courseDAO.create(course);
    }

    public List<Course> getCourses() {
        return courseDAO.getMatkul();
    }
    public int update(Course course, String kode) {
        return courseDAO.update(course, kode);
    }

    public int delete(String kode) {
        return courseDAO.delete(kode);
    }
    public List<Course> search(String keyword){
    return courseDAO.search(keyword);
}
}
