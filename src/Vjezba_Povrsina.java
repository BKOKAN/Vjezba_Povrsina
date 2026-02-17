import java.sql.SQLOutput;
import java.util.Scanner;

public class Vjezba_Povrsina {
    public static void main(String... args){
        Scanner input = new Scanner(System.in);
        System.out.println("Upisite duljinu pravokutnika:");
        double duljina = input.nextDouble();
        System.out.println("Upisite sirinu pravokutnika:");
        double sirina = input.nextDouble();
        double povrsina = sirina * duljina;
        System.out.println("Povrsina pravokutnika je: " + povrsina);
    }
}
