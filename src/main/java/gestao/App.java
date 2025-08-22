package gestao;

import DAO.ClienteDAO;
import DAO.ContratoAluguelDAO;
import DAO.ImovelDAO;

public class App
{
    public static void main( String[] args )
    {

        // testando o cadastro
        //ImovelDAO dao = new ImovelDAO();
        //System.out.println(dao.getDisponiveisAluguel());
        //dao.cadastrarImovel("casa", "Lindo", "Aventureiro", "rua n, 67954", 89.09);


        // cadastros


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
