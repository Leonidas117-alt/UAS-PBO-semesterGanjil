/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.model;

/**
 *
 * @author mstaf
 */
public abstract class Presiden {
    private String nama;
    private Integer usia;
    private Negara negara;
    
    public Presiden(String nama, Integer usia, Negara negara){
        this.nama = nama;
        this.usia = usia;
        this.negara = negara;
    }
    
    public String getNama(){
        return nama;
    }
    
    public void setNama(String nama){
        this.nama = nama;
    }
    
    public Integer getUsia(){
        return usia;
    }
    
    public void setUsia(Integer usia){
        this.usia = usia;
    }
    
    public Negara getNegara(){
        return negara;
    }
    
    public void setNegara(Negara negara){
        this.negara = negara;
    }
    
    public abstract String cekStatus();
}
