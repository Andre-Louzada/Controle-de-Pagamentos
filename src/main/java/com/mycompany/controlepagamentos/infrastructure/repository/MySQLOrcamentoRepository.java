package com.mycompany.controlepagamentos.infrastructure.repository;

//import com.mycompany.controlepagamentos.repository.IOrcamentoRepository;
//import com.mycompany.controlepagamentos.tratamento.Orcamento;
//import java.sql.*;
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//
//public class MySQLOrcamentoRepository implements IOrcamentoRepository {
//
//    private Connection connection;
//
//    public MySQLOrcamentoRepository() {
//        this.connection = new ConnectionFactory().getConnection();
//    }
//
//    @Override
//    public void adicionarOrcamento(Orcamento orcamento) {
//        String sql = "INSERT INTO orcamentos (paciente, data, valor, estado) VALUES (?, ?, ?, ?)";
//        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
//            stmt.setString(1, orcamento.getPaciente());
//            stmt.setTimestamp(2, Timestamp.valueOf(orcamento.getData()));
//            stmt.setDouble(3, orcamento.getValorTotal());
//            stmt.setString(4, orcamento.getEstado().name());
//            stmt.execute();
//        } catch (SQLException e) { throw new RuntimeException(e); }
//    }
//
//    @Override
//    public void editarOrcamento(Orcamento orcamento) {
//        String sql = "UPDATE orcamentos SET data=?, valor=?, estado=? WHERE paciente=?";
//        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
//            stmt.setTimestamp(1, Timestamp.valueOf(orcamento.getData()));
//            stmt.setDouble(2, orcamento.getValorTotal());
//            stmt.setString(3, orcamento.getEstado().name());
//            stmt.setString(4, orcamento.getPaciente());
//            stmt.executeUpdate();
//        } catch (SQLException e) { throw new RuntimeException(e); }
//    }
//
//    @Override
//    public void excluirOrcamentoPorPaciente(String nome) {
//        String sql = "DELETE FROM orcamentos WHERE paciente = ?";
//        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
//            stmt.setString(1, nome);
//            stmt.execute();
//        } catch (SQLException e) { throw new RuntimeException(e); }
//    }
//
//    @Override
//    public Orcamento buscarOrcamentoPorPaciente(String nome) {
//        String sql = "SELECT * FROM orcamentos WHERE paciente = ?";
//        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
//            stmt.setString(1, nome);
//            ResultSet rs = stmt.executeQuery();
//            if (rs.next()) return extrairOrcamento(rs);
//        } catch (SQLException e) { throw new RuntimeException(e); }
//        return null;
//    }
//
//    @Override
//    public List<Orcamento> buscarOrcamentosPorMes(int mes) {
//        String sql = "SELECT * FROM orcamentos WHERE MONTH(data) = ?";
//        return buscarLista(sql, String.valueOf(mes));
//    }
//
//    @Override
//    public List<Orcamento> buscarOrcamentosPorPeríodo(LocalDateTime inicio, LocalDateTime fim) {
//        List<Orcamento> lista = new ArrayList<>();
//        String sql = "SELECT * FROM orcamentos WHERE data BETWEEN ? AND ?";
//        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
//            stmt.setTimestamp(1, Timestamp.valueOf(inicio));
//            stmt.setTimestamp(2, Timestamp.valueOf(fim));
//            ResultSet rs = stmt.executeQuery();
//            while (rs.next()) lista.add(extrairOrcamento(rs));
//        } catch (SQLException e) { throw new RuntimeException(e); }
//        return lista;
//    }
//
//    @Override
//    public List<Orcamento> buscarOrcamentoPorEstado(OrcamentoState estado) {
//        return buscarLista("SELECT * FROM orcamentos WHERE estado = ?", estado.name());
//    }
//
//    // Métodos auxiliares para evitar repetição de código
//    private List<Orcamento> buscarLista(String sql, String parametro) {
//        List<Orcamento> lista = new ArrayList<>();
//        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
//            stmt.setString(1, parametro);
//            ResultSet rs = stmt.executeQuery();
//            while (rs.next()) lista.add(extrairOrcamento(rs));
//        } catch (SQLException e) { throw new RuntimeException(e); }
//        return lista;
//    }
//
//    private Orcamento extrairOrcamento(ResultSet rs) throws SQLException {
//        // Ajuste os nomes dos campos de acordo com sua classe Orcamento
//        String nome = rs.getString("paciente");
//        LocalDateTime data = rs.getTimestamp("data").toLocalDateTime();
//        double valor = rs.getDouble("valor");
//        OrcamentoState estado = OrcamentoState.valueOf(rs.getString("estado"));
//        
//        return new Orcamento(nome, data, valor, estado);
//    }
//}
