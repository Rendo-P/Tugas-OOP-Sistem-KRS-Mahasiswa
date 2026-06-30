/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;
import model.Lecturer;
import dao.LecturerDAO;

/**
 *
 * @author Pongo
 */
public class LecturerController {
     private LecturerDAO lecturerDAO = new LecturerDAO();

    public int create(Lecturer lecture) {
        //logic adalah cek apakah user sudah login atau belum
        return lecturerDAO.create(lecture);
    }

    public List<Lecturer> getLecturers() {
        return lecturerDAO.getLecturer();
    }
    public int update(Lecturer lecturer, String nidn) {
        return lecturerDAO.update(lecturer, nidn);
    }

    public int delete(String nidn) {
        return lecturerDAO.delete(nidn);
    }
    public List<Lecturer> search(String keyword){
    return lecturerDAO.search(keyword);
}
}
