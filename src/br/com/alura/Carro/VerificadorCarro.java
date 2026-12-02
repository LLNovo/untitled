package br.com.alura.Carro;


public class VerificadorCarro {
    public static void main(String[] args) {
    ModeloCarro c1 = new ModeloCarro();

    c1.setNome("FordKa");
    c1.setModelo("Sedan (FordKa+)");
    c1.setCor("Vermelho");
    c1.setAno(2020);
    c1.setPortas(4);

    c1.exibirInformacoes();
        System.out.println("_________________________________________________________________________________________");

    c1.recebeValor1(15020.42);
    c1.recebeValor2(20000);
    c1.recebeValor3(17100.41);

        System.out.println("_________________________________________________________________________________________");

    c1.verificaMaiorValor();
    c1.verificaMenorValor();
    }
}
