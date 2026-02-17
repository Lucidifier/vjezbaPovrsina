import java.util.Scanner;

public class Main {
    public static void main(String...  args) {
        System.out.println("unesi duljinu trokuta: ");
        Scanner unosDuljina = new Scanner(System.in);
        String unesenaDuljina = unosDuljina.nextLine();
        int duljina = Integer.valueOf(unesenaDuljina);

        System.out.println("unesi sirinu trokuta: ");
        Scanner unosSirine = new Scanner(System.in);
        int sirina = Integer.valueOf(unosSirine.nextLine());

        System.out.println("Povrsina trokuta iznosi: " + (duljina * sirina));

    }
}
