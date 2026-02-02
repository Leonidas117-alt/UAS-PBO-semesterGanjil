/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.model;

/**
 *
 * @author mstaf
 */
public class Negara {
    private String namaNegara;
    private StatusKonflik statusKonflik;
    private Integer jumlahPenduduk;


    public Negara(String namaNegara, StatusKonflik statusKonflik, Integer jumlahPenduduk){
        this.namaNegara = namaNegara;
        this.statusKonflik = statusKonflik;
        this.jumlahPenduduk = jumlahPenduduk;
    }

    public String getNamaNegara(){
        return namaNegara;
    }
    public void setNamaNegara(String namaNegara){
        this.namaNegara = namaNegara;
    }
    public StatusKonflik getStatusKonflik(){
        return statusKonflik;
    }
    public void setStatusKonflik(StatusKonflik statusKonflik){
        this.statusKonflik = statusKonflik;
    }
    public Integer getJumlahPenduduk(){
        return jumlahPenduduk;
    }

    public void setJumlahPenduduk(Integer jumlahPenduduk){
        this.jumlahPenduduk = jumlahPenduduk;
    }

    public String infoNegara(){
        return namaNegara + "(" + statusKonflik + ")";
    }
}