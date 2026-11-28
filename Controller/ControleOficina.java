package Controller;

import Model.Carro;
import Model.Cliente;
import Model.Mecanico;
import Model.OrdemServico;
import Model.Peca;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ControleOficina {
    private List<Cliente> clientes = new ArrayList<>();
    private List<Mecanico> mecanicos = new ArrayList<>();
    private List<OrdemServico> ordensServico = new ArrayList<>();

    //FUNCOES CLIENTE

    public Cliente cadastrarCliente(String cpf, String nome, String email, String telefone){
        if(jaExisteCliente(cpf)){
            throw new IllegalArgumentException("CPF ja cadastrado");
        }
        Cliente cliente = new Cliente(cpf, nome, email, telefone);
        clientes.add(cliente);
        return cliente;
    }

    public Cliente buscarCliente(String cpf){
        for(Cliente c : clientes){
            if(c.getCpf().equals(cpf)){
                return c;
            }
        }
        throw new IllegalArgumentException("Cliente ñ encontrado");
    }

    public boolean jaExisteCliente(String cpf){
        for(Cliente c : clientes){
            if(c.getCpf().equals(cpf)){
                return true;
            }
        }
        return false;
    }

    public void mostrarClientes(){
        int indice = 1;
        for(Cliente c : this.clientes){
            System.out.println(indice + ". " + c.toString());
            indice++;
        }
        
    }

    //FUNCOES MECANICO

    public Mecanico cadastrarMecanico(String nome, String email, String telefone){
        if(jaExisteMecanico(nome)){
            throw new IllegalArgumentException("Mecanico ja cadastrado");
        }
        Mecanico mec = new Mecanico(nome, email, telefone);
        mecanicos.add(mec);
        return mec;
    }

    public boolean jaExisteMecanico(String nome){
        for(Mecanico m : mecanicos){
            if(m.getNome().equals(nome)){
                return true;
            }
        }
        return false;
    }

    public Mecanico buscarMecanico(String nome){
        for(Mecanico m : mecanicos){
            if(m.getNome().equalsIgnoreCase(nome)){
                return m;
            }
        }
        throw new IllegalArgumentException("Mecanico nao encontrado");
    }

    public void mostrarMecanicos(){
        int indice = 1;
        for(Mecanico m : mecanicos){
            System.out.println(indice + ". " + m.getNome());
            indice++;
        }
    }

    //FUNCOES CARRO

    public Carro cadastrarCarro(String cpf,String placa, String modelo, String fabricante, int ano, int quilometragem){
        Cliente c = buscarCliente(cpf);
        if(jaExisteCarro(placa)){
            throw new IllegalArgumentException("O carro ja foi cadastrado anteriormente");
        }
        Carro carro = new Carro(c, placa, modelo, fabricante, ano, quilometragem);
        c.addCarro(carro);
        return carro;
    }

    public boolean jaExisteCarro(String placa){
        for(Cliente c : clientes){
            for(Carro carro : c.getCarros()){
                if(carro.getPlaca().equals(placa)){
                    return true;
                }
            }
        }
        return false;
    }

    public Carro buscarCarro(String placa){
        for(Cliente c : clientes){
            for(Carro carro : c.getCarros()){
                if(carro.getPlaca().equals(placa)){
                    return carro;
                }
            }
        }
        throw new IllegalArgumentException("Carro ñ Encontrado");
    }

    //ORDEM DE SERVICO

    public OrdemServico abrirOrdemServico(String descricao, Mecanico mecanico,
        float precoServico, String placa, boolean revisao, LocalDate dataInicio){
            Carro carro = buscarCarro(placa);
            OrdemServico novaOrdem = new OrdemServico(descricao, mecanico, dataInicio, precoServico, carro, revisao);
            ordensServico.add(novaOrdem);
            carro.adicionarOrdem(novaOrdem);
            return novaOrdem;
    }

    public OrdemServico buscarOrdem(int numero) {
        for (OrdemServico os : ordensServico) {
            if (os.getNumeroOrdem() == numero) return os;
        }
        throw new IllegalArgumentException("Ordem ñ encontrada");
    }

    public List<OrdemServico> getOrdensServico(){
        return ordensServico;
    }
    
    public OrdemServico fechaOrdem(int numeroOrdem, int kmNovo, LocalDate dataFim){
        OrdemServico ordem = buscarOrdem(numeroOrdem);
        if(!ordem.isAberta()){
            throw new IllegalArgumentException("Ordem ja fechada");
        }
        Carro c = ordem.getCarro();
        if(kmNovo < c.getQuilometragem()){
            throw new IllegalArgumentException("Quilometragem menor que a anterior");
        }
        c.setQuilometragem(kmNovo);
        ordem.fechaOrdem(dataFim);
        return ordem;
    }

    public void cadastrarPecaEmOrdem(int numOrdemr, String descricao, float preco, String fabricante){
        OrdemServico o = buscarOrdem(numOrdemr);
        if(o.isAberta()){
            o.addPeça(new Peca(descricao, preco, fabricante));
        }else{
            throw new IllegalArgumentException("Ordem ja fechada");
        }
    }


    //CONTROLE REVISOES

    public List<Carro> revisaoProximaOuVencida(){
        List<Carro> revisaoProxima = new ArrayList<>();
        for(Cliente c : clientes){
            for(Carro carro : c.getCarros()){
                if(carro.getProximaRevisao() != null && !(carro.getProximaRevisao().isAfter(LocalDate.now().plusWeeks(1)))){
                    revisaoProxima.add(carro);
                }
            }
        }
        return revisaoProxima;
    }



}