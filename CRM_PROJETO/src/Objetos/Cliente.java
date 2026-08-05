package Objetos;

public class Cliente {
    private String nome;
    private String cpf;
    private String data;
    private String email;
    private String cidade;
    private String telefone;
    private String estado;

    public Cliente(String nome, String cpf, String data, String email,
                   String cidade, String telefone, String estado) {
        this.nome = nome;
        this.cpf = cpf;
        this.data = data;
        this.email = email;
        this.cidade = cidade;
        this.telefone = telefone;
        this.estado = estado;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return String.format(
                "Nome: %s%nCPF: %s%nData de nascimento: %s%nTelefone: %s%nEmail: %s%nCidade: %s%nEstado: %s",
                nome, cpf, data, telefone, email, cidade, estado
        );
    }
}