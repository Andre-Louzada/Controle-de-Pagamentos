/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos.domain.model.orcamento;

import com.mycompany.controlepagamentos.domain.model.parcela.Parcela;
import com.mycompany.controlepagamentos.Paciente;
import com.mycompany.controlepagamentos.Procedimento;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author Selmo
 */
public class Orcamento {
    private Paciente paciente;
    private List<Procedimento> procedimentos;
    private String formaPagto;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;
    private OrcamentoState estado;
    private BigDecimal preco;
    private int qtdParcela;
    private String id;
    private BigDecimal valorPendente;
    private int qtdParcelasPendentes;
    private List<Parcela> parcelas;
    

    public Orcamento(Paciente paciente, List<Procedimento> procedimentos, String formaPagto, LocalDateTime dataInicio, LocalDateTime dataFim, int qtdParcela) {
        if(paciente == null) throw new IllegalArgumentException("Paciente é obrigatório");
        if(qtdParcela < 1) throw new IllegalArgumentException("O número de parcelas deve ser Positivo!");
        if(procedimentos == null || procedimentos.isEmpty()) throw new IllegalArgumentException("Impossível criar um orçamento sem tratamento!");
        
        this.id = UUID.randomUUID().toString();
        this.paciente = paciente;
        this.procedimentos = procedimentos;
        this.formaPagto = formaPagto;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.estado = new PendenteState(this);
        this.preco = calcularPrecoTotal();
        this.qtdParcela = qtdParcela;
    }

    public void setProcedimetos(List<Procedimento> procedimetos) {
        this.procedimentos = procedimetos;
    }

    public String getFormaPagto() {
        return formaPagto;
    }

    public void setFormaPagto(String formaPagto) {
        this.formaPagto = formaPagto;
    }

    public LocalDateTime getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDateTime dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDateTime getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDateTime dataFim) {
        this.dataFim = dataFim;
    }

    public OrcamentoState getEstado() {
        return estado;
    }

    public void setEstado(OrcamentoState estado) {
        this.estado = estado;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public Paciente getPaciente() {
        return paciente;
    }
    
    public String getNomePaciente() {
        return paciente.getNome();
    }

    public int getQtdParcela() {
        return qtdParcela;
    }

    public void setQtdParcela(int qtdParcela) {
        this.qtdParcela = qtdParcela;
    }

    public String getId() {
        return id;
    }
    
    public BigDecimal getValorPendente() {
        return valorPendente;
    }

    public int getQtdParcelasPendentes() {
        return qtdParcelasPendentes;
    }
    
    public void aprovar() {
        estado.aprovar();
    }

    public void finalizar() {
        estado.finalizar();
    }

    public void cancelar() {
        estado.cancelar();
    }

    private BigDecimal calcularPrecoTotal() {
        BigDecimal valor = BigDecimal.ZERO;
        for(Procedimento p : procedimentos){
            if(p.getPreco() != null) {
                valor = valor.add(p.getPreco());
            }
        }
        return valor;
    }
    
    

}
