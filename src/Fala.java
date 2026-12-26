import java.util.Scanner;

public class Fala {
    Scanner scanner = new Scanner(System.in);


    public String frases;

    @Override
    public String toString(){
        return frases;
    }


    public Fala(String frases) {
        this.frases = frases;
    }

    public Fala() {
    }
}
