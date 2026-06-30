/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author bagus
 */
public class Person {
    public String idCard;
    public String name;
    
    public Person(String idCard, String name){
        this.idCard = idCard;
        this.name = name;
    }
     public String getCardID(){
        return idCard;
    }
}
