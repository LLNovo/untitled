package br.com.alura.Carro;

public class Carro {
    private String nome;
    private double preco1, preco2, preco3;
    private double maiorValor, menorValor;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco1() {
        return preco1;
    }

    public void setPreco1(double preco1) {
        this.preco1 = preco1;
    }

    public double getPreco2() {
        return preco2;
    }

    public void setPreco2(double preco2) {
        this.preco2 = preco2;
    }

    public double getPreco3() {
        return preco3;
    }

    public void setPreco3(double preco3) {
        this.preco3 = preco3;
    }

    public void recebeValor1(double valor) {
        setPreco1(valor);
        System.out.println("Valor ano 1: R$" + getPreco1());
    }

    public void recebeValor2(double valor) {
        setPreco2(valor);
        System.out.println("Valor ano 2: R$" + getPreco2());
    }

    public void recebeValor3(double valor) {
        setPreco3(valor);
        System.out.println("Valor ano 3: R$" + getPreco3());
    }

    public double verificaMaiorValor() {
        if (getPreco1() > getPreco2() & getPreco1() > getPreco3()) {
            System.out.println("O maior valor é: R$" + getPreco1());
            return maiorValor = getPreco1();
        } else if (getPreco2() > getPreco1() && getPreco2() > getPreco3()) {
            System.out.println("O maior valor é: R$" + getPreco2());
            return maiorValor = getPreco2();
        } else if (getPreco3() > getPreco1() && getPreco3() > getPreco2()) {
            System.out.println("O maior valor é: R$" + getPreco3());
            return maiorValor = getPreco3();
        }
        return maiorValor;
    }

    public double verificaMenorValor() {
        if (getPreco1() < getPreco2() & getPreco1() < getPreco3()) {
            System.out.println("O menor valor é: R$" + getPreco1());
            return menorValor = getPreco1();
        } else if (getPreco2() < getPreco1() && getPreco2() < getPreco3()) {
            System.out.println("O menor valor é: R$" + getPreco2());
            return menorValor = getPreco2();
        } else if (getPreco3() < getPreco1() && getPreco3() < getPreco2()) {
            System.out.println("O menor valor é: R$" + getPreco3());
            return menorValor = getPreco3();
        }
        return menorValor;

    }
}


