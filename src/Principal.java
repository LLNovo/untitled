import br.com.alura.calculadora.CaclculadoraDeTempo;
import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;

public class Principal {
        public static void main(String[] args) {

        Filme meuFilme = new Filme();

        meuFilme.setNome("Teste");
        meuFilme.setAnoDeLancamento(2020);
        meuFilme.setDuracaoEmMinutos(240);



        meuFilme.exibirFichaTecnica();

        meuFilme.avalia(3);
        meuFilme.avalia(5);
        meuFilme.avalia(5);
        meuFilme.avalia(2);
        

                System.out.println(meuFilme.getSomaAvaliacao());
                System.out.println(meuFilme.getTotalDeAvaliacao());

                System.out.println(meuFilme.pegaMedia());
//________________________________________________________________________________________________________________

                Serie seinfeld = new Serie();
                seinfeld.setNome("Seinfeld");
                seinfeld.setAnoDeLancamento(1989);
                seinfeld.exibirFichaTecnica();
                seinfeld.setTemporadas(9);
                seinfeld.setEpisodiosPorTemporada(22);
                seinfeld.setMinutosPorEpisodio(30);

                System.out.println("Minutos por EP: " + seinfeld.getMinutosPorEpisodio());
                System.out.println("Para maratonar Seinfeld: " + seinfeld.getDuracaoEmMinutos());

                Filme outroFilme = new Filme();

                outroFilme.setNome("Teste2");
                outroFilme.setAnoDeLancamento(2023);
                outroFilme.setDuracaoEmMinutos(100);


                CaclculadoraDeTempo calculadora = new CaclculadoraDeTempo();
                calculadora.inclui(meuFilme);
                calculadora.inclui(outroFilme);
                calculadora.inclui(seinfeld);
                System.out.println(calculadora.getTempoTotal());


        }

    }