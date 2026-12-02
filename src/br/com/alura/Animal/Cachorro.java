package br.com.alura.Animal;

public class Cachorro extends Animal{


    @Override
    public void emitirSom() {
        System.out.println("Au Au Au! :P");
    }

    public void abanarRabo(){
        System.out.println("Abanando o Rabo...");
    }
}
