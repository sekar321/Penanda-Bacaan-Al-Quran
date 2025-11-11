/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;

public class Surah {
    private String surah;
    private int ayat;
    private LocalDate tanggal;

    public Surah(String surah, int ayat, LocalDate tanggal) {
        this.surah = surah;
        this.ayat = ayat;
        this.tanggal = tanggal;
    }

    public String getSurah() {
        return surah;
    }

    public int getAyat() {
        return ayat;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public void setSurah(String surah) {
        this.surah = surah;
    }

    public void setAyat(int ayat) {
        this.ayat = ayat;
    }

    public void setTanggal(LocalDate tanggal) {
        this.tanggal = tanggal;
    }
    
    
}
