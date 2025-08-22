package gestao;

import DAO.ClienteDAO;
import DAO.ContratoAluguelDAO;
import DAO.ImovelDAO;
import entidade.ContratoAluguel;
import entidade.Imovel;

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



        // listagens
        // listar os imoveis disponiveis para aluguel
        ImovelDAO dao = new ImovelDAO();
        System.out.println(dao.getDisponiveisAluguel());

        // listar contratos ativos
        ContratoAluguelDAO dao2 = new ContratoAluguelDAO();
        System.out.println(dao2.getContratosAtivos());

        // listar os clientes com mais contratos
        ClienteDAO dao3 = new ClienteDAO();
        System.out.println(dao3.getClientesComMaisContratos());

        // listar os contratos expirando nos proximos 30 dias
        ContratoAluguelDAO dao4 = new ContratoAluguelDAO();
        System.out.println(dao4.getContratosExpirando());
    }
}
