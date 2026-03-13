package br.com.fiap.entities;

public class Colaborador {

    //tipos de dados
    private String nome;
    private String cpf;
    private int idade;
    private double altura;
    private Endereco endereco;


    //getters e setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    //toString()
    @Override
    public String toString() {
        return "Colaborador" +
                "INFORMAÇÕES DO COLABORADOR\n nome='" + nome + '\'' +
                "\ncpf='" + cpf + '\'' +
                "\nidade=" + idade +
                "\naltura=" + altura + endereco;
    }
}
