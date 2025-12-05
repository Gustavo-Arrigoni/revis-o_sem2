package revisão;

import java.util.Scanner;

public class XP {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		System.out.println("Quanto de XP o jogador possui?");
		int xp = ler.nextInt();

		if (xp <= 100) {
			System.out.println("Noob");
		}
		if (xp > 100 && xp <= 500) {
			System.out.println("Aprendiz");
		}
		if (xp > 500 && xp <= 1000) {
			System.out.println("Pro");
		}
		if (xp > 1000) {
			System.out.println("Lendário");
		}ler.close();

	}

}
