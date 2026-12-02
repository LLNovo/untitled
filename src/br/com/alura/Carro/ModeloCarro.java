package br.com.alura.Carro;

import java.sql.SQLOutput;

public class ModeloCarro extends Carro{
    private String modelo;
    private String cor;
    private int ano;
    private int portas;

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public int getPortas() {
        return portas;
    }

    public void setPortas(int portas) {
        this.portas = portas;
    }

    public void exibirInformacoes(){
        System.out.println("Nome do Carro: " + getNome());
        System.out.println("Modelo do Carro: " + getModelo());
        System.out.println("Ano de Fabricação: " + getAno());
        System.out.println("Pintura: " + getCor());
        System.out.println("Quantidade de portas: " + getPortas());

    }
}

