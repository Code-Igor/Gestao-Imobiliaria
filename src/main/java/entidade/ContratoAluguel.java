package entidade;

import java.sql.Timestamp;


public class ContratoAluguel {
    private long id;
    private long clienteId;
    private long imovelId;
    private double valor;
    private Timestamp dataInicio;
    private Timestamp dataFim;
    private boolean ativo;


    public ContratoAluguel (){}


    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getClienteId() { return clienteId; }
    public void setClienteId(long clienteId) { this.clienteId = clienteId; }

    public long getImovelId() { return imovelId; }
    public void setImovelId(long imovelId) { this.imovelId = imovelId; }

    public void setValor(double valor) {this.valor = valor;}
    public double getValor() {return valor;}

    public void setDataInicio(Timestamp dataInicio) {this.dataInicio = dataInicio;}
    public Timestamp getDataInicio() {return dataInicio;}

    public void setDataFim(Timestamp dataFim) {this.dataFim = dataFim;}
    public Timestamp getDataFim() {return dataFim;}

    public void setAtivo(boolean ativo) {this.ativo = ativo;}
    public boolean getAtivo() {return ativo;}


    @Override
    public String toString() {
        return "Contrato ALuguel{" +
                "id=" + id +
                ", clienteId='" + clienteId + '\'' +
                ", imovelId='" + imovelId + '\'' +
                ", valor='" + valor + '\'' +
                ", dataInicio='" + dataInicio + '\'' +
                ", dataFim='" + dataFim + '\'' +
                ", ativo='" + ativo + '\'' +
                '}';
    }
}
