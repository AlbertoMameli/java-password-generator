import java.util.Scanner;

public class PasswordGenerator {
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Inserisci il tuo nome: ");
    String nome = scanner.nextLine();

    System.out.println("Inserisci il tuo cognome: ");
    String cognome = scanner.nextLine();

    System.out.println("Inserisci il tuo colore preferito");
    String colore = scanner.nextLine();

    System.out.println("inserisci l'anno di nascita:");
    String anno = scanner.nextLine();
    System.out.println("inserisci mese di nascita:");
    String mese = scanner.nextLine();
    System.out.println("inserisci giorno di nascita:");
    String giorno = scanner.nextLine();
    int somma = Integer.valueOf(anno)+Integer.valueOf(mese)+Integer.valueOf(giorno);

    System.out.println(nome+"-"+cognome+"-"+colore+"-"+somma);



    


    



    scanner.close();
}
}
