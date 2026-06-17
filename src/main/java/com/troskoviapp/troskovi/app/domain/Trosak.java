/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.troskoviapp.troskovi.app.domain;

/**
 *
 * @author ThinkPad
 */
public class Trosak {
    private Long id;
    private String naziv;
    private double iznos;
    private String status; //planiran ili realizovan

    public Trosak(Long id, String naziv, double iznos) {
        this.id = id;
        this.naziv = naziv;
        this.iznos = iznos;
        this.status = "planiran";
    }

    public Trosak() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public double getIznos() {
        return iznos;
    }

    public void setIznos(double iznos) {
        this.iznos = iznos;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    //pomocna metoda za jsp prikaz
    public boolean isPlaniran(){
        return "planiran".equals(this.status);
    }
}
