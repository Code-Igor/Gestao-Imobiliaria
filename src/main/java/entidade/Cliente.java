package entidade;

public class Cliente {
    private long id;
    private String cpf;
    private String nome;
    private String email;


    public Cliente () {}

    // getter e setters

    public long getId() { return id; }
    public void setId(long id) {this.id = id;}

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email;}




    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", cpf='" + cpf + '\'' +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
