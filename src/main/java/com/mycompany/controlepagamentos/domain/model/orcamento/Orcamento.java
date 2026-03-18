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
import java.util.Map;

/**
 *
 * @author Selmo
 */
public class Orcamento {
    private Paciente paciente;
    private List<Procedimento> procedimetos;
    private Map formaPagto;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;
    private OrcamentoState estado;
    private BigDecimal preco;
    private int qtdParcela;
    private String id;
    private BigDecimal valorPendente;
    private int qtdParcelasPendentes;
    private List<Parcela> parcelas;
    

    public Orcamento(Paciente paciente,List<Procedimento> procedimetos, Map formaPagto, LocalDateTime dataInicio, LocalDateTime dataFim, OrcamentoState estado, BigDecimal preco, int qtdParcela) {
        this.paciente = paciente;
        this.procedimetos = procedimetos;
        this.formaPagto = formaPagto;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.estado.setEstado( new PendenteState(this));
        this.preco = preco;
        this.qtdParcela = qtdParcela;
    }

    public List<Procedimento> getProcedimetos() {
        return procedimetos;
    }

    public void setProcedimetos(List<Procedimento> procedimetos) {
        this.procedimetos = procedimetos;
    }

    public Map getFormaPagto() {
        return formaPagto;
    }

    public void setFormaPagto(Map formaPagto) {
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

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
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

    public Paciente getPaciente() {
        return paciente;
    }
    
    public String getNomePaciente() {
        return paciente.getNome();
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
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

    public void setId(String id) {
        this.id = id;
    }

    public BigDecimal getValorPendente() {
        return valorPendente;
    }

    public void setValorPendente(BigDecimal valorPendente) {
        this.valorPendente = valorPendente;
    }

    public int getQtdParcelasPendentes() {
        return qtdParcelasPendentes;
    }

    public void setQtdParcelasPendentes(int qtdParcelasPendentes) {
        this.qtdParcelasPendentes = qtdParcelasPendentes;
    }
    
}
