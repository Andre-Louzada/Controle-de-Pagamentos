/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos.aplication.DTOs;

import com.mycompany.controlepagamentos.domain.model.parcela.Parcela;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author Selmo
 */
public class OrcamentoOutputDTO {
    private List<String> procedimentos;
    private BigDecimal valorTotal;
    //dados da Parcela
    private List<String> data;
    private List<String> nParcela;
    private List<String> valorParcela;
    private String nomePaciente;
    private String nomeFuncionario;
    private List<String> nomesProcedimentosDisponiveis; // Apenas para popular a jTbtProcedimentos inicial
    
    // Dados atualizados dinamicamente pelo Presenter/Controller
    private BigDecimal valorTotalCalculado;
    private List<ParcelaDTO> parcelasCalculadas; 

    public List<String> getProcedimentos() {
        return procedimentos;
    }

    public void setProcedimentos(List<String> procedimentos) {
        this.procedimentos = procedimentos;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }

    public List<String> getnParcela() {
        return nParcela;
    }

    public void setnParcela(List<String> nParcela) {
        this.nParcela = nParcela;
    }

    public List<String> getValorParcela() {
        return valorParcela;
    }

    public void setValorParcela(List<String> valorParcela) {
        this.valorParcela = valorParcela;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public String getNomeFuncionario() {
        return nomeFuncionario;
    }

    public void setNomeFuncionario(String nomeFuncionario) {
        this.nomeFuncionario = nomeFuncionario;
    }

    public List<String> getNomesProcedimentosDisponiveis() {
        return nomesProcedimentosDisponiveis;
    }

    public void setNomesProcedimentosDisponiveis(List<String> nomesProcedimentosDisponiveis) {
        this.nomesProcedimentosDisponiveis = nomesProcedimentosDisponiveis;
    }

    public BigDecimal getValorTotalCalculado() {
        return valorTotalCalculado;
    }

    public void setValorTotalCalculado(BigDecimal valorTotalCalculado) {
        this.valorTotalCalculado = valorTotalCalculado;
    }

    public List<ParcelaDTO> getParcelasCalculadas() {
        return parcelasCalculadas;
    }

    public void setParcelasCalculadas(List<ParcelaDTO> parcelasCalculadas) {
        this.parcelasCalculadas = parcelasCalculadas;
    }
    
    

}
