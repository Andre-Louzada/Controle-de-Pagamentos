/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos.aplication.DTOs;

import java.math.BigDecimal;

/**
 *
 * @author André
 */
public class ProcedimentoDTO {
    private String nome;
    private BigDecimal valorDigitado;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getValorDigitado() {
        return valorDigitado;
    }

    public void setValorDigitado(BigDecimal valorDigitado) {
        this.valorDigitado = valorDigitado;
    }
    
}
