package br.com.fiap.entities;

public class Endereco {

    private String logadouro;
    private String cep;
    private int numero;
    private String complemento;
    private String bairro;
    private String cidade;
    private String estado;

    //getters and setters

    public String getLogadouro() {
        return logadouro;
    }

    public void setLogadouro(String logadouro) {
        this.logadouro = logadouro;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    //toString()
    @Override
    public String toString() {
        return "\n\nEndereco" +
                "\nlogadouro='" + logadouro + '\'' +
                "\ncep='" + cep + '\'' +
                "\nnumero=" + numero +
                "\ncomplemento='" + complemento + '\'' +
                "\nbairro='" + bairro + '\'' +
                "\ncidade='" + cidade + '\'' +
                "\nestado='" + estado + '\'';
    }
}
