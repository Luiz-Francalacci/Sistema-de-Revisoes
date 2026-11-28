package Model;

public class Peca {

    private String descricao;
    private float preco;
    private String fabricante;

    public Peca(String descricao, float preco, String fabricante) {
        this.descricao = descricao;
        this.preco = preco;
        this.fabricante = fabricante;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    


    


}
