package Model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Carro {

    private Cliente cliente;
    private String placa;
    private String modelo;
    private String fabricante;
    private int ano;
    private int quilometragem;
    private List<OrdemServico> ordensServico = new ArrayList<>();
    private LocalDate proximaRevisao;

    
    public Carro(Cliente cliente, String placa, String modelo, String fabricante, int ano, int quilometragem) {
        this.cliente = cliente;
        this.placa = placa;
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.ano = ano;
        this.quilometragem = quilometragem;
    }

    public Cliente getCliente() {
        return cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    public String getPlaca() {
        return placa;
    }
    public void setPlaca(String placa) {
        this.placa = placa;
    }
    public String getModelo() {
        return modelo;
    }
    public String getFabricante() {
        return fabricante;
    }
    public int getAno() {
        return ano;
    }
    public int getQuilometragem() {
        return quilometragem;
    }
    public void setQuilometragem(int quilometragem) {
        this.quilometragem = quilometragem;
    }
    public LocalDate getProximaRevisao() {
        return proximaRevisao;
    }
    public void setProximaRevisao(LocalDate proximaRevisao) {
        this.proximaRevisao = proximaRevisao;
    }
    public void adicionarOrdem(OrdemServico ordem){
        this.ordensServico.add(ordem);
    }
    public List<OrdemServico> consultarHistorico(){
        List<OrdemServico> historico = new ArrayList<>();
        for(OrdemServico x : this.ordensServico){
            if(!(x.isAberta())){
                historico.add(x);
            }
        }
        return historico;
    }
    public List<OrdemServico> consultarOrdensAbertas(){
        List<OrdemServico> abertas = new ArrayList<>();
        for(OrdemServico x : this.ordensServico){
            if(x.isAberta()){
                abertas.add(x);
            }
        }
        return abertas;
    }

    
    public String toString() {
        return "Carro: [ Modelo: " + modelo + " Placa: "  + placa + " Cliente: " + cliente + "]";
    }

    




}
