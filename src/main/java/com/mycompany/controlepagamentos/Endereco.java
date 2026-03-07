/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos;

/**
 *
 * @author Selmo
 */
public class Endereco {
    private String cidade;
    private String UF;
    private String rua;
    private int numero;
    private int apt;

    public String getCidade() {
        return cidade;
    }

    public Endereco(String cidade, String UF, String rua, int numero, int apt) {
        this.cidade = cidade;
        this.UF = UF;
        this.rua = rua;
        this.numero = numero;
        this.apt = apt;
    }
    
    public Endereco(String cidade, String UF, String rua, int numero) {
        this.cidade = cidade;
        this.UF = UF;
        this.rua = rua;
        this.numero = numero;
        this.apt = 0;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getUF() {
        return UF;
    }

    public void setUF(String UF) {
        this.UF = UF;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getApt() {
        return apt;
    }

    public void setApt(int apt) {
        this.apt = apt;
    }
    
    
}
