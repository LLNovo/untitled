package br.com.alura.Animal;

public class Gato extends Animal{

    @Override
    public void emitirSom() {
        System.out.println("Miau! Miauu!");
    }

    public void arranharMoveis(){
        System.out.println("Afiando minhas unhas neste móvel...");
    }
}
