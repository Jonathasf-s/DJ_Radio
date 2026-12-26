import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import static java.lang.Math.random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Random random = new Random();
        Scanner scanner= new Scanner(System.in);

        Musica [] playlist ={
                new Musica("suco verde", "Algusto chapa"),
                new Musica("Periodo feril","Vanessa VivaVulva"),
                new Musica("Rachadura na casa da Vizinha","Vanessa VivaVulva"),
                new Musica("Lambidas de uma noite sem saliva", "Sedento"),
                new Musica("Choro de prazer", "Bento Trimilique")
        };

        ArrayList<Fala>falas = new ArrayList<>();
                falas.add(new Fala("Bio ABOBORA TROPICAL é a nova tendencia "));
                falas.add(new Fala("o Filosofo Piton foi o maior de todos os tempos -- Diz analistas "));
                falas.add(new Fala("Houve um tiroteio na rua 32 com a 44, bem no ponto de intersegçao com a 67 e 98 "));
                falas.add(new Fala("Beba milkshake de MORANGO - E MUITTO CREMOSOOSOOOO "));

        int escolha;
        do {
            System.out.println("1 -> Crie sua noticia \n2 -> siga normalmente");
            escolha = scanner.nextInt();
            scanner.nextLine();
            switch (escolha) {
                case 1:
                    System.out.println("escreva sua frase");
                    String frase = scanner.nextLine();
                    falas.add(new Fala(frase));
                    break;
                case 2:
                    break;
                default:
                    System.out.println("insira um numero valido");
                    break;
            }
        }while(escolha != 2);

        int x = random.nextInt(playlist.length);

        int y = random.nextInt(falas.size());


             EscolhaDeFrases(falas,y);

             int limite =2;

            for (int i = 0; i <= limite; i++) {
                int ultimo = x;
                x = random.nextInt(playlist.length);

                if (ultimo == x) {
                    limite++;
                    continue;
                }
                sorteio(playlist, x);
            }



    }

    public static void sorteio(Musica [] a, int x){
        System.out.println("vc esta ouvindo:  " + a[x].toString());
    }

    public static void EscolhaDeFrases(ArrayList<Fala> a, int x){
        System.out.println(a.get(x));


    }
}