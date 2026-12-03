package Model;

import java.time.LocalDate;
public class OrdemServico {

    private static int numOrdem = 1;
    private Carro carro;
    private int numeroOrdem;
    private String descricao;
    private Mecanico mecanico;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private float precoServico;
    private Revisao historicoRevisao;
    private boolean revisao = false;
    private boolean aberta = true;

    
    public OrdemServico(String descricao, Mecanico mecanico, LocalDate dataInicio, float precoServico, Carro carro, boolean revisao) {
        this.numeroOrdem = numOrdem++;
        this.descricao = descricao;
        this.mecanico = mecanico;
        this.dataInicio = dataInicio;
        this.precoServico = precoServico;
        this.carro = carro;
        this.revisao = revisao;
    }

    public int getNumeroOrdem() {
        return numeroOrdem;
    }

    public void setNumeroOrdem(int numeroOrdem) {
        this.numeroOrdem = numeroOrdem;
    }

    public String getDescricao() {
        return descricao;
    }
    
    public Carro getCarro() {
        return carro;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Mecanico getMecanico() {
        return mecanico;
    }

    public void setMecanico(Mecanico mecanico) {
        this.mecanico = mecanico;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }


    public float getPrecoServico() {
        return precoServico;
    }

    public boolean isAberta() {
        return aberta;
    }

    public void fechaOrdem(LocalDate fim) {
        if(this.aberta){
            this.dataFim = fim;
            this.aberta = false;
        
            if(this.revisao){
                this.historicoRevisao = new Revisao(this.dataFim);
                carro.setProximaRevisao(this.historicoRevisao.getProximaRevisao());
            }
        }
    }

    @Override
    public String toString() {
        if(this.isAberta()){
            return "OrdemServico [Numero da Ordem:" + numeroOrdem + 
                    ", Descricao: " + descricao + ", Mecanico:" + mecanico.getNome()
                    + ", Data de Inicio do Servico: " + dataInicio + "]";
        }else{
            return "OrdemServico [Numero da Ordem:" + numeroOrdem + 
                    ", Descricao: " + descricao + ", Mecanico:" + mecanico.getNome()
                    + ", Data de Inicio do Servico: " + dataInicio + ", Data Fim do Servico :" + dataFim + "]";
        }
    }

    


}
