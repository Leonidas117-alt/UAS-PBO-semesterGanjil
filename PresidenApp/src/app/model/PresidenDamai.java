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
public class PresidenDamai extends Presiden implements Pemerintahan {
    private String fokusPembangunan;
    private Integer anggaranSosial;
    
    public PresidenDamai(String nama, Integer usia, Negara negara, String fokusPembangunan, Integer anggaranSosial){
        super(nama, usia, negara);
        this.fokusPembangunan = fokusPembangunan;
        this.anggaranSosial = anggaranSosial;
    }
    
    public String getTipePresiden(){
        return"Presiden Negara Damai";
    }
    
    @Override
    public void memimpin(){
        System.out.println(getNama() + "Memimpin negara damai dengan pendekatan diplomasi");
    }
    
    @Override
    public void buatKebijakan(){
        System.out.println("Kebijakan: Fokus pada kesejanteraan dan pembangunan");
    }
    
    public void tampilkanFokus(){
        System.out.println("Fokus pembangunan" + fokusPembangunan);
    }
    
    public Integer getAnggaranSosial(){
        return anggaranSosial;
    }
    
    public void setAnggaranSosial(Integer anggaranSosial){
        this.anggaranSosial = anggaranSosial;
    }
    
    @Override
    public String cekStatus(){
        return "Negara dalam kondisi damai";
    }
}
