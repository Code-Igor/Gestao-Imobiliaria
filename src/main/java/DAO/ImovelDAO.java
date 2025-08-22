package DAO;

import entidade.Imovel;

import java.sql.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.ArrayList;

public class ImovelDAO extends BaseDAO{

    public void cadastrarImovel (String tipo, String descricao, String regiao, String endereco, double areaM2) {

        String sql = "call cadastrar_imovel(?, ?, ?, ?, ?)";

        // Converte o double areaM2 para BigDecimal
        BigDecimal bigDecimalAreaM2 = BigDecimal.valueOf(areaM2);

        try {
            Connection conn = this.con();
            CallableStatement stmt = conn.prepareCall(sql);

            // parametros
            stmt.setString(1, tipo);
            stmt.setString(2, descricao);
            stmt.setString(3, regiao);
            stmt.setString(4, endereco);
            stmt.setBigDecimal(5, bigDecimalAreaM2);

            // executa a procedure
            stmt.execute();

            System.out.println("Imóvel cadastrado com sucesso!");

        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar imóvel: " + e.getMessage());
        }
    }


    public List<Imovel> getDisponiveisAluguel() {

        String sql = "SELECT id_imovel, tipo, descricao, regiao, endereco, area_m2, data_criacao, disponivel_aluguel FROM IMOVEL WHERE disponivel_aluguel = TRUE";

        List<Imovel> imoveisDisponiveis = new ArrayList<>();

        try {
            Connection conn = this.con();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Imovel imovel = new Imovel();
                imovel.setId(rs.getLong("id_imovel"));
                imovel.setTipo(rs.getString("tipo"));
                imovel.setDescricao(rs.getString("descricao"));
                imovel.setRegiao(rs.getString("regiao"));
                imovel.setEndereco(rs.getString("endereco"));
                imovel.setAreaM2(rs.getDouble("area_m2"));
                imovel.setDataCriacao(rs.getTimestamp("data_criacao"));
                imovel.setDisponivelAluguel(rs.getBoolean("disponivel_aluguel"));
                //
                imoveisDisponiveis.add(imovel);

                System.out.println("Operação realizada com sucesso.");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao listar imóveis disponíveis: " + e.getMessage());
        }
        return imoveisDisponiveis;
    }
}
