package gestao;

import DAO.ClienteDAO;
import DAO.ContratoAluguelDAO;
import DAO.ImovelDAO;

import java.time.LocalDateTime;

public class App
{
    public static void main( String[] args )
    {

        // objetos das classes
        ImovelDAO iml = new ImovelDAO();
        ClienteDAO clt = new ClienteDAO();
        ContratoAluguelDAO cna = new ContratoAluguelDAO();

        // cadastros
        iml.cadastrarImovel("casa", "Lindo", "Aventureiro", "rua n, 67954", 89.09);
        clt.cadastrarCliente("12345678910", "Cholito", "cholito@gmail.com");
        cna.cadastrarContratoAluguel(1,1,4000.00, "2025-08-22T10:00:00", "2025-08-29T10:00:00");


        // listagens
        // listar os imoveis disponiveis para aluguel
        System.out.println(iml.getDisponiveisAluguel());

        // listar contratos ativos
        System.out.println(cna.getContratosAtivos());

        // listar os clientes com mais contratos
        System.out.println(clt.getClientesComMaisContratos());

        // listar os contratos expirando nos proximos 30 dias
        System.out.println(cna.getContratosExpirando());
    }
}
