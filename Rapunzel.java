package revisão;

import java.util.Scanner;
import java.util.Random;

public class Rapunzel {

	public static void main(String[] args) {

		Random random = new Random();
		Scanner ler = new Scanner(System.in);
		
		int tentativa;
		int rapunzel = random.nextInt(51);

		do {
			System.out.println("A torre tem 50 andares");
			System.out.println("Em qual andar está Rapunzel?");
			tentativa = ler.nextInt();
		} while (tentativa != rapunzel);
		System.out.println("Você encontrou a Rapunzel no " + rapunzel + "° andar!");
		ler.close();
	}

}