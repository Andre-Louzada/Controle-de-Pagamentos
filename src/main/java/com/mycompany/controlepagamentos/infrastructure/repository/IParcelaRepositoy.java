/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.controlepagamentos.infrastructure.repository;

import com.mycompany.controlepagamentos.Paciente;
import com.mycompany.controlepagamentos.domain.model.parcela.Parcela;
import com.mycompany.controlepagamentos.domain.model.parcela.ParcelaState;
import java.time.LocalDateTime;

/**
 *
 * @author André
 */
public interface IParcelaRepositoy {
    public void criarParcela();
    public void buscarParcelaPorPaciente(Paciente paciente);
    public void buscarParcelaPorEstado(ParcelaState estado);
    public void buscarParcelaPorDataDeVencimento(LocalDateTime data);
    public void buscarParcelaPorDataDePagamento(LocalDateTime data);
    public void editarParcela(Parcela parcela);
    public void excluirParcela(Parcela parcela);
}
