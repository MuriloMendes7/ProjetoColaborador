package br.com.fiap.entities;

public class Produto {

    private int codigo;
    private String marca;
    private String tipo;
    private double preco;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "\n\nINFORMAÇÕES DO PRODUTO\ncodigo=" + codigo +
                "\nmarca='" + marca + '\'' +
                "\ntipo='" + tipo + '\'' +
                "\npreco=" + preco;
    }
}
