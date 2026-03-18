/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos.domain.model.parcela;

/**
 *
 * @author André
 */
public class AbertaState extends ParcelaState{
    public AbertaState(Parcela parcela){
        super(parcela);
    }
    
    @Override
    public void tornarVencida(){
        //todo registar log
        parcela.setEstado(new VencidaState(parcela));
    }
    
    @Override
    public void pagar(){
        //todo registar log
        parcela.setEstado(new PagaState(parcela));
    }
    
    @Override
    public void tornarPendente(){
        //todo registar log
        parcela.setEstado(new PendenteState(parcela));
    }
}
