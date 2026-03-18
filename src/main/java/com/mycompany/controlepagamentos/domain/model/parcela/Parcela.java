/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos.domain.model.parcela;

import com.mycompany.controlepagamentos.Paciente;
import com.mycompany.controlepagamentos.domain.model.orcamento.OrcamentoState;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

/**
 *
 * @author André
 */
public class Parcela {
    
    private String id;
    private LocalDateTime vencimento;
    private Paciente paciente;
    private BigDecimal valor;
    private Map formaPagamento;
    private LocalDateTime dataPagamento;
    private BigDecimal desconto;
    private BigDecimal juros;
    private BigDecimal valorPago;
    private ParcelaState estado;
    private int numero;

    public Parcela(LocalDateTime vencimento, Paciente paciente, BigDecimal valor, Map formaPagamento, ParcelaState estado, int numero) {
        this.vencimento = vencimento;
        this.paciente = paciente;
        this.valor = valor;
        this.formaPagamento = formaPagamento;
        this.estado = estado;
        this.numero = numero;
    }

    public String getId() {
        return id;
    }

    public LocalDateTime getVencimento() {
        return vencimento;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public Map getFormaPagamento() {
        return formaPagamento;
    }

    public LocalDateTime getDataPagamento() {
        return dataPagamento;
    }

    public BigDecimal getDesconto() {
        return desconto;
    }

    public BigDecimal getJuros() {
        return juros;
    }

    public BigDecimal getValorPago() {
        return valorPago;
    }

    public ParcelaState getEstado() {
        return estado;
    }

    public int getNumero() {
        return numero;
    }

    public void setFormaPagamento(Map formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public void setDataPagamento(LocalDateTime dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    public void setDesconto(BigDecimal desconto) {
        this.desconto = desconto;
    }

    public void setJuros(BigDecimal juros) {
        this.juros = juros;
    }

    public void setValorPago(BigDecimal valorPago) {
        this.valorPago = valorPago;
    }

    public void setEstado(ParcelaState estado) {
        this.estado = estado;
    }
    
    public void pagar() {
        this.estado.pagar();
    }
    
    public void abrir() {
        this.estado.abrir();
    }
    
    public void tornarVencida() {
        this.estado.tornarVencida();
    }
    
    public void tornarPendente() {
        this.estado.tornarPendente();
    }
   
}
