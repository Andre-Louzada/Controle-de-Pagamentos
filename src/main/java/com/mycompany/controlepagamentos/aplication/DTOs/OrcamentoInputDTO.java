/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos.aplication.DTOs;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author Selmo
 */
public class OrcamentoInputDTO {
    private List<ProcedimentoDTO> procedimentosSelecionados;
    
    private String formaPagamento;
    private int qtdParcela;
    private LocalDate data;

    public List<ProcedimentoDTO> getProcedimentosSelecionados() {
        return procedimentosSelecionados;
    }

    public void setProcedimentosSelecionados(List<ProcedimentoDTO> procedimentosSelecionados) {
        this.procedimentosSelecionados = procedimentosSelecionados;
    }


    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public int getQtdParcela() {
        return qtdParcela;
    }

    public void setQtdParcela(int qtdParcela) {
        this.qtdParcela = qtdParcela;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

   
   
}
