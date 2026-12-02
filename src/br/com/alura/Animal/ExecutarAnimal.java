package br.com.alura.Animal;

public class ExecutarAnimal extends Animal {
   public static void main(String[] args) {

        Gato g1 = new Gato();

       g1.setNome("Sagwa");
       g1.setPorte("Médio");
       g1.setRaca("Siamês");
       g1.setSexo("Fêmea");
       g1.setIdade(7);

        g1.exibirFicha();
        g1.emitirSom();
        g1.arranharMoveis();

       System.out.println("__________________________________________________________________________________________");

       Cachorro c1 = new Cachorro();

       c1.setNome("Zeca");
       c1.setPorte("Médio");
       c1.setRaca("Poodle Standard");
       c1.setSexo("Macho");
       c1.setIdade(11);

       //conheçam o Zeca: O zeCachorro, o zeCão :)

       c1.exibirFicha();
       c1.emitirSom();
       c1.abanarRabo();
    }
}
