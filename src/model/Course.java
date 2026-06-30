/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * 
 */
public class Course {
    private String code;
    private String courseName;
    private int sks;
    private int smester;
    
    public Course(String Code, int SKS, int Semester, String NamaMK){
        this.code = Code;
        this.courseName = NamaMK;
        this.sks = SKS;
        this.smester = Semester;
    }


    public String toString(){
        return this.courseName;
        
    }
    public String getCode(){
        return code;
        
    }
    public String getCoursename(){
        return courseName;
    }
    public int getSks(){
        return sks;
    }
    public int getSmester(){
        return smester;
    }
}
