/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos.tratamento;

/**
 *
 * @author Selmo
 */
public class EmAndamentoState extends TratamentoState {

    public EmAndamentoState(Tratamento tratamento) {
        super(tratamento);
    }

    @Override
    public void finalizar() {
        System.out.println("Finalizando o tratamento...");
        this.tratamento.setEstado(new ConcluidoState(this.tratamento));
    }
    @Override
    public void cancelar(){
        this.tratamento.setEstado(new CanceladoState(this.tratamento));
    }   
}
