/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos.tratamento;

/**
 *
 * @author Selmo
 */
public abstract class TratamentoState {
    protected Tratamento tratamento;
    
    public TratamentoState(Tratamento tratamento){
        this.tratamento = tratamento;
    }
    public void setEstado(TratamentoState estado){
        tratamento.setEstado(estado);
    }
    public String getEstado(){
        return this.getClass().getSimpleName();
    }
    
    public void aprovar(){
        throw new RuntimeException("Impossivel Inciar um tratamento estando" + getEstado());
    }
    public void finalizar(){
        throw new RuntimeException("Impossivel Finalizar um tratamento estando" + getEstado());
    }
    public void cancelar(){
        throw new RuntimeException("Impossivel Cancelar um tratamento estando" + getEstado());
    }
}
