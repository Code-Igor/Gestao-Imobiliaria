package entidade;

import java.sql.Timestamp;

public class Imovel {

    private long id;
    private String tipo;
    private String descricao;
    private String regiao;
    private String endereco;
    private double areaM2;
    private Timestamp dataCriacao;
    private boolean disponivelAluguel;

    // construtor vazio
    public Imovel () {}

    // getter e setters

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public void setDescricao(String descricao) {this.descricao = descricao;}
    public String getDescricao() {return descricao;}

    public void setRegiao(String regiao) {this.regiao = regiao;}
    public String getRegiao() {return regiao;}

    public void setEndereco(String endereco) {this.endereco = endereco;}
    public String getEndereco() {return endereco;}

    public void setAreaM2(double areaM2) {this.areaM2 = areaM2;}
    public double getAreaM2() {return areaM2;}

    public void setDataCriacao(Timestamp dataCriacao) {this.dataCriacao = dataCriacao;}
    public Timestamp getDataCriacao() {return dataCriacao;}

    public void setDisponivelAluguel(boolean disponivelAluguel) {this.disponivelAluguel = disponivelAluguel;}
    public boolean getDisponivelAluguel (){return disponivelAluguel;}


    @Override
    public String toString() {
        return "Imovel{" +
                "id=" + id +
                ", tipo='" + tipo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", regiao='" + regiao + '\'' +
                ", endereco='" + endereco + '\'' +
                ", areaM2='" + areaM2 + '\'' +
                ", dataCriacao='" + dataCriacao + '\'' +
                ", disponivelAluguel='" + disponivelAluguel + '\'' +
                '}';
    }
}
