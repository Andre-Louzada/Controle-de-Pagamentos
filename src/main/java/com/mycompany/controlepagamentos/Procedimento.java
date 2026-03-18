/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos;

import java.math.BigDecimal;

/**
 *
 * @author Selmo
 */
public class Procedimento {
    private String id;
    private String nome;
    private BigDecimal preco;
    
//    private List<Map> dente;
//    private LocalDateTime dataInicio;
//    private LocalDateTime dataFim; 

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPreco() {
        return preco;
    }
}
