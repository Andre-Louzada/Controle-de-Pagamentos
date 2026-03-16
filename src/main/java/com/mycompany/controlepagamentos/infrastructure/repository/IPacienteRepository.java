/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.controlepagamentos.infrastructure.repository;

import com.mycompany.controlepagamentos.Paciente;

/**
 *
 * @author Selmo
 */
public interface IPacienteRepository {
    Paciente buscarPacientePorCPF(String cpf);
    Paciente buscarPacientePorNome(String nome);
    void cadastrarPaciente(Paciente paciente);
    void atualizarPaciente(Paciente paciente);
    void excluirPaciente(String cpf); 
}
