/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author bagus
 */
public class Lecturer extends Person{
    private String nidn;
    private String expertise;
    
    public Lecturer(String idCard, String name, String nidn, String expertise){
        super(idCard, name);
        
        this.nidn = nidn;
        this.expertise = expertise;
    }
    @Override
    public String toString(){
        return name;
    }
    public String getidCard(){
        return idCard;
    }
    public String getName(){
        return name;
    }
    public String getExpertise(){
        return expertise;
    }
    public String getNIDN(){
        return nidn;
    }
}
