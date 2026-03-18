/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos.domain.model.parcela;

/**
 *
 * @author André
 */
public abstract class ParcelaState {
    protected Parcela parcela;
    
    public ParcelaState(Parcela parcela){
        this.parcela = parcela;
    }
    
    public String getEstado(){
        return this.getClass().getSimpleName();
    }
    
    
    public void pagar(){
        throw new RuntimeException("Impossivel Pagar uma parcela que está" + getEstado());
    }
    public void abrir(){
        throw new RuntimeException("Impossivel Abrir uma parcela que está" + getEstado());
    }
    public void tornarVencida(){
        throw new RuntimeException("Impossivel tornar Vencida uma parcela que está" + getEstado());
    }
    public void tornarPendente(){
        throw new RuntimeException("Impossivel tornar Pendente uma parcela que está" + getEstado());
    }
}   
