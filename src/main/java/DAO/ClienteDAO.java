package DAO;

import entidade.Cliente;
import entidade.Imovel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO extends BaseDAO{

    public void cadastrarCliente (String cpf, String nome, String email) {

        String sql = "call cadastrar_cliente(?, ?, ?)";

        try {
            Connection conn = this.con();
            CallableStatement stmt = conn.prepareCall(sql);

            // parametros
            stmt.setString(1, cpf);
            stmt.setString(2, nome);
            stmt.setString(3, email);

            // executa a procedure
            stmt.execute();

            System.out.println("Cliente cadastrado com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar cliente: " + e.getMessage());
        }
    }


    public List<Cliente> getClientesComMaisContratos() {

        // query do sql que vai fazer
        //  o trabalho de selecionar os clientes com mais contratos e de ordenar
        String sql = "SELECT\n" +
                "    c.id_cliente,\n" +
                "    c.nome,\n" +
                "    c.cpf,\n" +
                "    c.email,\n" +
                "    COUNT(ct.id_contrato) AS total_contratos\n" +
                "FROM\n" +
                "    CLIENTE AS c\n" +
                "INNER JOIN\n" +
                "    CONTRATO_ALUGUEL AS ct ON c.id_cliente = ct.id_cliente\n" +
                "GROUP BY\n" +
                "    c.id_cliente, c.nome, c.cpf\n" +
                "ORDER BY\n" +
                "    total_contratos DESC;";

        List<Cliente> clientesComMaisContratos = new ArrayList<>();

        try {
             Connection conn = this.con();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery();

             while (rs.next()){
                    Cliente cliente = new Cliente();
                    cliente.setId(rs.getLong("id_cliente"));
                    cliente.setCpf(rs.getString("cpf"));
                    cliente.setNome(rs.getString("nome"));
                    cliente.setEmail(rs.getString("email"));
            }

            System.out.println("Operação realizada com sucesso.");

        } catch (SQLException e) {
            System.err.println("Erro ao listar clientes com mais contratos: " + e.getMessage());
        }
        return clientesComMaisContratos;
    }
}