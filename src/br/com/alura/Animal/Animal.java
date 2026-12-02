package br.com.alura.Animal;

public class Animal {
    private String nome;
    private String porte;
    private String sexo;
    private int idade;
    private String raca;

    public String getPorte() {
        return porte;
    }

    public void setPorte(String porte) {
        this.porte = porte;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void exibirFicha(){
        System.out.println("Nome: " + getNome());
        System.out.println("Idade: " + getIdade());
        System.out.println("Porte: " + getPorte());
        System.out.println("Sexo: " + getSexo());
        System.out.println("Raça: " + getRaca());

    }

    public void emitirSom(){
        System.out.println("Emitindo som: ");
    }

}
