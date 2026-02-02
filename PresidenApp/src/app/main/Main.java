/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app.main;

import app.model.*;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author mstaf
 */
public class Main {
    static ArrayList<Presiden> daftarPresiden = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    
    public static void main(String[]args){
        int pilihan = -1;
        
        do {
            tampilMenu();
            System.out.print("pilih menu: ");
            
            try {
                pilihan = Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e){
                System.out.println("Input Harus Berupa Angka Yang Tertera!!!");
                continue;
            }
            
            switch(pilihan){
                case 1:
                    tambahData();
                    break;
                case 2:
                    tampilData();
                    break;
                case 3:
                    cariData();
                    break;
                case 4:
                    ubahData();
                    break;
                case 5:
                    cekStatus();
                    break;
                case 0:
                    System.out.println("Keluar dari program");
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
            }
        } while(pilihan !=0);
    }
    
    static void tampilMenu(){
        System.out.println("\n=== Menu Aplikasi Presiden ===");
        System.out.println("1. Tambah data");
        System.out.println("2. Tampilkan data");
        System.out.println("3. Cari data");
        System.out.println("4. Ubah data");
        System.out.println("5. Cek Status Data");
        System.out.println("0.Get OUT!!! ");
    }
    
    static void tambahData(){
        System.out.println("\n=== Tambah Data Presiden ===");

        System.out.print("Nama Presiden        : ");
        String nama = input.nextLine();

        System.out.print("Usia                 : ");
        int usia = Integer.parseInt(input.nextLine());

        System.out.print("Nama Negara          : ");
        String namaNegara = input.nextLine();

        System.out.print("Jumlah Penduduk      : ");
        int penduduk = Integer.parseInt(input.nextLine());

        System.out.print("Status Konflik (KONFLIK/DAMAI): ");
        StatusKonflik status = StatusKonflik.valueOf(
                input.nextLine().toUpperCase()
        );

        Negara negara = new Negara(namaNegara, status, penduduk);

        System.out.println("\nTipe Presiden:");
        System.out.println("1. Presiden Konflik");
        System.out.println("2. Presiden Damai");
        System.out.print("Pilih: ");
        int tipe = Integer.parseInt(input.nextLine());

        Presiden presiden;

        if (tipe == 1){
            System.out.print("Jumlah Pasukan       : ");
            int pasukan = Integer.parseInt(input.nextLine());

            System.out.print("Strategi Militer     : ");
            String strategi = input.nextLine();

            presiden = new PresidenKonflik(
                nama, usia, negara, pasukan, strategi
            );

        } else if (tipe == 2){
            System.out.print("Fokus Pembangunan    : ");
            String fokus = input.nextLine();

            System.out.print("Anggaran Sosial      : ");
            int anggaran = Integer.parseInt(input.nextLine());

            presiden = new PresidenDamai(
                nama, usia, negara, fokus, anggaran
            );

        } else {
            System.out.println("Tipe tidak valid!");
            return;
        }

        daftarPresiden.add(presiden);
        System.out.println("✅ Data presiden berhasil ditambahkan!");
    }

    
    static void tampilData(){
        System.out.println("\n=== Daftar Presiden ===");

        if (daftarPresiden.isEmpty()){
            System.out.println("Belum ada data presiden.");
            return;
        }

        int no = 1;
        for (Presiden p : daftarPresiden){
            System.out.println("\nData ke-" + no++);
            System.out.println("Nama Presiden : " + p.getNama());
            System.out.println("Usia          : " + p.getUsia());
            System.out.println("Negara        : " + p.getNegara().infoNegara());
            System.out.println("Status        : " + p.cekStatus());
        }
    }
    
    static void cariData(){
        System.out.println("\n=== Cari Data Presiden ===");

        if (daftarPresiden.isEmpty()){
            System.out.println("Data presiden masih kosong.");
            return;
        }

        System.out.print("Masukkan nama presiden yang dicari: ");
        String keyword = input.nextLine().toLowerCase();

        boolean ditemukan = false;

        for (Presiden p : daftarPresiden){
            if (p.getNama().toLowerCase().contains(keyword)){
                System.out.println("\nData ditemukan:");
                System.out.println("Nama Presiden : " + p.getNama());
                System.out.println("Usia          : " + p.getUsia());
                System.out.println("Negara        : " + p.getNegara().infoNegara());
                System.out.println("Status        : " + p.cekStatus());
                ditemukan = true;
            }
        }

        if (!ditemukan){
            System.out.println("Data presiden tidak ditemukan.");
        }
    }
    
    static void ubahData(){
        System.out.println("\n=== Ubah Data Presiden ===");

        if (daftarPresiden.isEmpty()){
            System.out.println("Data presiden masih kosong.");
            return;
        }

        System.out.print("Masukkan nama presiden yang ingin diubah: ");
        String keyword = input.nextLine().toLowerCase();

        boolean ditemukan = false;

        for (Presiden p : daftarPresiden){
            if (p.getNama().toLowerCase().equals(keyword)){
                ditemukan = true;

                System.out.print("Nama baru (kosongkan jika tidak diubah): ");
                String namaBaru = input.nextLine();
                if (!namaBaru.isEmpty()){
                    p.setNama(namaBaru);
                }

                System.out.print("Usia baru (0 jika tidak diubah): ");
                int usiaBaru = Integer.parseInt(input.nextLine());
                if (usiaBaru > 0){
                    p.setUsia(usiaBaru);
                }

                if (p instanceof PresidenKonflik){
                    PresidenKonflik pk = (PresidenKonflik) p;

                    System.out.print("Jumlah pasukan baru (0 jika tidak diubah): ");
                    int pasukan = Integer.parseInt(input.nextLine());
                    if (pasukan > 0){
                        pk.setJumlahPasukan(pasukan);
                    }

                    System.out.print("Strategi militer baru (kosongkan jika tidak diubah): ");
                    String strategi = input.nextLine();
                    if (!strategi.isEmpty()){
                        System.out.println("Strategi diperbarui.");
                    }
                }

                if (p instanceof PresidenDamai){
                    PresidenDamai pd = (PresidenDamai) p;

                    System.out.print("Anggaran sosial baru (0 jika tidak diubah): ");
                    int anggaran = Integer.parseInt(input.nextLine());
                    if (anggaran > 0){
                        pd.setAnggaranSosial(anggaran);
                    }

                    System.out.print("Fokus pembangunan baru (kosongkan jika tidak diubah): ");
                    String fokus = input.nextLine();
                    if (!fokus.isEmpty()){
                        System.out.println("Fokus pembangunan diperbarui.");
                    }
                }

                System.out.println("✅ Data berhasil diperbarui.");
                break;
            }
        }

        if (!ditemukan){
        System.out.println("Presiden tidak ditemukan.");
        }
    }

    
    static void cekStatus(){
        System.out.println("\n=== Cek Status Negara Presiden ===");

        if (daftarPresiden.isEmpty()){
            System.out.println("Belum ada data presiden.");
            return;
        }

        int no = 1;
        for (Presiden p : daftarPresiden){
            System.out.println("\nData ke-" + no++);
            System.out.println("Nama Presiden : " + p.getNama());
            System.out.println("Negara        : " + p.getNegara().getNamaNegara());
            System.out.println("Status Negara : " + p.cekStatus());
        }
    }

}
