package com.mycompany.controlepagamentos;

import com.mycompany.controlepagamentos.tratamento.Tratamento;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Paciente {
    private String nome;
    private String cpf;
    private String telefone;
    private List<Tratamento> tratamento;
    private Endereco Endereco;
    private String nomeMae;
    private LocalDateTime dataNascimento;
    private LocalDateTime dataCriacao;
    
    public Paciente(String nome, String cpf, String telefone, List<Tratamento> tratamento, Endereco Endereco, String nomeMae, LocalDateTime dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.tratamento = tratamento;
        this.Endereco = Endereco;
        this.nomeMae = nomeMae;
        this.dataNascimento = dataNascimento;
        setDataCriacao(LocalDateTime.now());
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public List<Tratamento> getTratamento() {
        return tratamento;
    }

    public void setTratamento(List tratamento) {
        this.tratamento = tratamento;
    }

    public Endereco getEndereco() {
        return Endereco;
    }

    public void setEndereco(Endereco Endereco) {
        this.Endereco = Endereco;
    }

    public String getNomeMae() {
        return nomeMae;
    }

    public void setNomeMae(String nomeMae) {
        this.nomeMae = nomeMae;
    }

    public LocalDateTime getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDateTime dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
    
    
    
}
