package Model;

import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String cpf;
    private String nome;
    private String email;
    private String telefone;
    private List<Carro> carros = new ArrayList<>();


    public Cliente(String cpf, String nome, String email, String telefone) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }


    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public List<Carro> getCarros() {
        return carros;
    }

    public void addCarro(Carro carro){
        this.carros.add(carro);
    }

    public void removeCarro(String placa){
        carros.removeIf(carro -> carro.getPlaca().equals(placa));
    }


    
    public String toString() {
        return "Cliente [CPF: " + cpf + ", Nome: " + nome + ", Email: " 
        + email + ", Telefone: " + telefone + "]";
    }


    
    


}
