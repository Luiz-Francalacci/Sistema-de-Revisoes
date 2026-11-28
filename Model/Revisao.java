package Model;

import java.time.LocalDate;

public class Revisao {


    private LocalDate dataUltimaRevisao;
    private LocalDate proximaRevisao;

    public Revisao(LocalDate dataUltimaRevisao){
        this.dataUltimaRevisao = dataUltimaRevisao;
        this.proximaRevisao = this.dataUltimaRevisao.plusYears(1);
    }

    public LocalDate getDataUltimaRevisao() {
        return dataUltimaRevisao;
    }

    public void setDataUltimaRevisao(LocalDate dataUltimaRevisao) {
        this.dataUltimaRevisao = dataUltimaRevisao;
    }

    public LocalDate getProximaRevisao(){
        return this.proximaRevisao;
    }

    

}
