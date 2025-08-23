package DAO;

import entidade.ContratoAluguel;

import java.sql.*;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Timestamp;
import java.time.LocalDateTime;

public class ContratoAluguelDAO extends BaseDAO{

    public  void cadastrarContratoAluguel (long idCliente, long idImovel, double valor, String dataInicioStr, String dataFimStr) {

        String sql = "call cadastrar_contrato_aluguel(?, ?, ?, ?, ?)";

        // fazendo as conversões
        LocalDateTime dataInicio = LocalDateTime.parse(dataInicioStr);
        LocalDateTime dataFim = LocalDateTime.parse(dataFimStr);

        try {
            Connection conn = this.con();
            CallableStatement stmt = conn.prepareCall(sql);

            // parametros
            stmt.setLong(1, idCliente);
            stmt.setLong(2, idImovel);
            stmt.setDouble(3, valor);
            stmt.setObject(4, Timestamp.valueOf(dataInicio));
            stmt.setObject(5, Timestamp.valueOf(dataFim));

            // executa a procedure
            stmt.execute();

            System.out.println("Contrato cadastrado com sucesso!");

        } catch (DateTimeParseException e) { // verificando se o erro foi referente a data
            System.err.println("Erro de formato de data: " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar contrato: " + e.getMessage());
        }
    }

    public List<ContratoAluguel> getContratosAtivos() {

        String sql = "SELECT id_contrato, id_cliente, id_imovel, valor, data_inicio, data_fim, ativo FROM CONTRATO_ALUGUEL WHERE ativo = TRUE";

        List<ContratoAluguel> contratosAtivos = new ArrayList<>();

        try {
            Connection conn = this.con();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                ContratoAluguel contratoAtivo = new ContratoAluguel();
                contratoAtivo.setId(rs.getLong("id_contrato"));
                contratoAtivo.setId(rs.getLong("id_cliente"));
                contratoAtivo.setId(rs.getLong("id_imovel"));
                contratoAtivo.setValor(rs.getDouble ("valor"));
                contratoAtivo.setDataInicio(rs.getTimestamp("data_inicio"));
                contratoAtivo.setDataFim(rs.getTimestamp("data_fim"));
                contratoAtivo.setAtivo(rs.getBoolean("ativo"));
                //
                contratosAtivos.add(contratoAtivo);
            }
            System.out.println("Operação realizada com sucesso.");

        } catch (SQLException e) {
            System.err.println("Erro ao listar contratos ativos: " + e.getMessage());
        }
        return contratosAtivos;
    }


    public List<ContratoAluguel> getContratosExpirando () {

        String sql = "SELECT\n" +
                "    *\n" +
                "FROM\n" +
                "    CONTRATO_ALUGUEL\n" +
                "WHERE\n" +
                "    data_fim BETWEEN CURRENT_DATE AND (CURRENT_DATE + INTERVAL '30 days');";

        List<ContratoAluguel> contratosExpirando = new ArrayList<>();


        try {
            Connection conn = this.con();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                ContratoAluguel contratoExpirando = new ContratoAluguel();
                contratoExpirando.setId(rs.getLong("id_contrato"));
                contratoExpirando.setId(rs.getLong("id_cliente"));
                contratoExpirando.setId(rs.getLong("id_imovel"));
                contratoExpirando.setValor(rs.getDouble ("valor"));
                contratoExpirando.setDataInicio(rs.getTimestamp("data_inicio"));
                contratoExpirando.setDataFim(rs.getTimestamp("data_fim"));
                contratoExpirando.setAtivo(rs.getBoolean("ativo"));
                //
                contratosExpirando.add(contratoExpirando);

                System.out.println(contratoExpirando.getId());
                System.out.println(contratoExpirando.getAtivo());
            }

            System.out.println("Operação realizada com sucesso.");

        } catch (SQLException e) {
            System.err.println("Erro ao listar contratos ativos: " + e.getMessage());
        }
        return contratosExpirando;
    }
}