/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.controlepagamentos.infrastructure.repository;

import com.mycompany.controlepagamentos.domain.model.orcamento.Orcamento;
import com.mycompany.controlepagamentos.domain.model.orcamento.OrcamentoState;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author Selmo
 */
public interface IOrcamentoRepository {
    public Orcamento buscarOrcamentoPorPaciente(String nome);
    //List<Orcamento> buscarOrcamentosPorSemana(LocalDateTime inicio, LocalDateTime fim);
    public List<Orcamento> buscarOrcamentosPorMes(int mes);
    public List<Orcamento> buscarOrcamentosPorPeríodo(LocalDateTime inicio, LocalDateTime fim);
    public List<Orcamento> buscarOrcamentoPorEstado(OrcamentoState estado);
    public void adicionarOrcamento(Orcamento orcamento);
    public void excluirOrcamentoPorPaciente(String nome);
    public void editarOrcamento(Orcamento orcamento);
}
