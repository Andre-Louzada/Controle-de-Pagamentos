/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos.domain.model.orcamento;

/**
 *
 * @author Selmo
 */
public class PendenteState extends OrcamentoState {

    public PendenteState(Orcamento tratamento) {
        super(tratamento);
    }

    @Override
    public void aprovar() {
        System.out.println("Iniciando o tratamento...");
        this.tratamento.setEstado(new EmAndamentoState(this.tratamento));
    }
    
    @Override
    public void cancelar() {
        System.out.println("Cancelando o tratamento pendente...");
        this.tratamento.setEstado(new CanceladoState(this.tratamento));
    }

}
