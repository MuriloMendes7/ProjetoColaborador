package br.com.fiap.main;

import br.com.fiap.entities.Colaborador;
import br.com.fiap.entities.Endereco;
import br.com.fiap.entities.Produto;

import javax.swing.*;

public class TesteSistema {

    static String texto(String j){
        return JOptionPane.showInputDialog(j);
    };
    static int inteiro(String j){
        return Integer.parseInt(JOptionPane.showInputDialog(j));
    };
    static double real(String j){
        return Double.parseDouble(JOptionPane.showInputDialog(j));
    };



    public static void main(String[] args) {


    //instanciar objetos

        Colaborador objcolaborador = new Colaborador();
        Endereco objendereco = new Endereco();
        Produto objproduto = new Produto();

        objcolaborador.setNome(texto("Nome: "));
        objcolaborador.setCpf(texto("CPF: "));
        objcolaborador.setAltura(real("Altura: "));
        objcolaborador.setIdade(inteiro("Idade: "));
        objcolaborador.setEndereco(objendereco);

        objendereco.setLogadouro(texto("Logadouro: "));
        objendereco.setNumero(inteiro("Número: "));
        objendereco.setComplemento(texto("Complemento: "));
        objendereco.setCep(texto("CEP: "));
        objendereco.setBairro(texto("Bairro: "));
        objendereco.setCidade(texto("Cidade: "));
        objendereco.setEstado(texto("Estado: "));

        objproduto.setCodigo(inteiro("Código: "));
        objproduto.setMarca(texto("Marca: "));
        objproduto.setTipo(texto("Tipo: "));
        objproduto.setPreco(real("Preço: "));

    //saídas

        System.out.println(objcolaborador + " " + objproduto);
    }






}
