package br.com.alura.screenmatch.modelos;

public class Titulo {

    public String nome;
    private int anoDeLancamento;
    private  int somaAvaliacao;
    private double totalDeAvaliacao;
    private  int duracaoEmMinutos;
    private double avaliacao;

    public int getSomaAvaliacao(){
        return somaAvaliacao;
    }

    public double getTotalDeAvaliacao(){
        return totalDeAvaliacao;

    }

    public String getNome() {
        return nome;
    }

    public int getAnoDeLancamento() {
        return anoDeLancamento;
    }

    public int getDuracaoEmMinutos() {
        return duracaoEmMinutos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAnoDeLancamento(int anoDeLancamento) {
        this.anoDeLancamento = anoDeLancamento;
    }

    public void setDuracaoEmMinutos(int duracaoEmMinutos) {
        this.duracaoEmMinutos = duracaoEmMinutos;
    }

    public void exibirFichaTecnica() {

        System.out.println(nome);
        System.out.println("Ano de Lançamento:" + anoDeLancamento);

    }

    public void avalia (double nota){

        somaAvaliacao += nota;
        totalDeAvaliacao++;


    }

    public double pegaMedia(){
        return somaAvaliacao / totalDeAvaliacao;


    }
}
