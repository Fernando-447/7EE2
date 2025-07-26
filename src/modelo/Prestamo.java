/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.time.LocalDate;

/**
 *
 * @author Mr.Robot
 */
public class Prestamo {
    private int cvePreMat;
    private String numTraDoc;
    private String numConAlu;
    private byte cveAlu;
    private String gruAlu;
    private String mat;
    private String obs;
    private LocalDate fecSal;
    private LocalDate fecEnt;

    public Prestamo() {
    }

    public Prestamo(int cvePreMat, String numTraDoc, String numConAlu, byte cveAlu, String gruAlu, String mat, String obs, LocalDate fecSal, LocalDate fecEnt) {
        this.cvePreMat = cvePreMat;
        this.numTraDoc = numTraDoc;
        this.numConAlu = numConAlu;
        this.cveAlu = cveAlu;
        this.gruAlu = gruAlu;
        this.mat = mat;
        this.obs = obs;
        this.fecSal = fecSal;
        this.fecEnt = fecEnt;
    }
    
    // Setters

    public void setCvePreMat(int cvePreMat) {
        this.cvePreMat = cvePreMat;
    }

    public void setNumTraDoc(String numTraDoc) {
        this.numTraDoc = numTraDoc;
    }

    public void setNumConAlu(String numConAlu) {
        this.numConAlu = numConAlu;
    }

    public void setCveAlu(byte cveAlu) {
        this.cveAlu = cveAlu;
    }

    public void setGruAlu(String gruAlu) {
        this.gruAlu = gruAlu;
    }

    public void setMat(String mat) {
        this.mat = mat;
    }

    public void setObs(String obs) {
        this.obs = obs;
    }

    public void setFecSal(LocalDate fecSal) {
        this.fecSal = fecSal;
    }

    public void setFecEnt(LocalDate fecEnt) {
        this.fecEnt = fecEnt;
    }
    
    // Getters

    public int getCvePreMat() {
        return cvePreMat;
    }

    public String getNumTraDoc() {
        return numTraDoc;
    }

    public String getNumConAlu() {
        return numConAlu;
    }

    public byte getCveAlu() {
        return cveAlu;
    }

    public String getGruAlu() {
        return gruAlu;
    }

    public String getMat() {
        return mat;
    }

    public String getObs() {
        return obs;
    }

    public LocalDate getFecSal() {
        return fecSal;
    }

    public LocalDate getFecEnt() {
        return fecEnt;
    }

}
