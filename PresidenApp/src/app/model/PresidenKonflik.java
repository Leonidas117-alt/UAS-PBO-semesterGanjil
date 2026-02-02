/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.model;

import app.service.Pemerintahan;
/**
 *
 * @author mstaf
 */
public class PresidenKonflik extends Presiden implements Pemerintahan {
    private Integer jumlahPasukan;
    private String strategiMiliter;
    
    public PresidenKonflik(String nama, Integer usia, Negara negara, Integer jumlahPasukan, String strategiMiliter){
        super(nama, usia, negara);
        this.jumlahPasukan = jumlahPasukan;
        this.strategiMiliter = strategiMiliter;
    }
    

    public String getTipePresiden(){
        return "Presiden Negara Konflik";
    }
    
    @Override
    public void memimpin(){
        System.out.println(getNama() + "Memimpin negara konflik dengan pendekatan militer");
    }
    
    @Override
    public void buatKebijakan(){
        System.out.println("Kebijakan:Fokus pada keamanan dan stabilitas nasional ");
    }
    
    public void tampilkanStrategi(){
        System.out.println("Strategi militer" + strategiMiliter);
    }
    
    public Integer getJumlahPasukan(){
        return jumlahPasukan;
    }
    
    public void setJumlahPasukan(Integer jumlahPasukan){
        this.jumlahPasukan = jumlahPasukan;
    }
    
    @Override
    public String cekStatus(){
        return "Negara dalam kondisi konflik";
    }
    
}
