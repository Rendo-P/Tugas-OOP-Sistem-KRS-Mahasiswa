/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.KRSDAO;
import java.util.List;
import model.KRS;
import model.Student;

/**
 *
 * @author Pongo
 */
public class KRSController {

    private KRSDAO krsDAO = new KRSDAO();

    // Menyimpan data KRS
    public int create(Student student, KRS krs){
        return krsDAO.create(student, krs);
    }

    // Mengambil seluruh data KRS
    public List<KRS> getKRS(){
        return krsDAO.getKRS();
    }

    // Mengubah data KRS
    public int update(Student student, KRS krs){
        return krsDAO.update(student, krs);
    }

    // Menghapus data KRS
    public int delete(int idKRS){
        return krsDAO.delete(idKRS);
    }
    public List<KRS> search(String keyword){
        return krsDAO.search(keyword);
    }
}
