/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos.tratamento;

import com.mycompany.controlepagamentos.Procedimento;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Selmo
 */
public class Tratamento {
    private List<Procedimento> procedimetos;
    private Map formaPagto;
    private LocalDateTime dataInicio;
    private LocalDateTime dataFim;
    private TratamentoState estado;
    private BigDecimal preco;

    public Tratamento(List<Procedimento> procedimetos, Map formaPagto, LocalDateTime dataInicio, LocalDateTime dataFim, TratamentoState estado, BigDecimal preco) {
        this.procedimetos = procedimetos;
        this.formaPagto = formaPagto;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.estado.setEstado( new PendenteState(this));
        this.preco = preco;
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

    public TratamentoState getEstado() {
        return estado;
    }

    public void setEstado(TratamentoState estado) {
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
}
