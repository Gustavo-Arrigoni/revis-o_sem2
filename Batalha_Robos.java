package revisão;

import java.util.Scanner;

public class Batalha_Robos {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		int forcaRobo1 = 0;
		int forcaRobo2 = 0;
		System.out.println("Qual a força do robô 1 de 0 a 100 ? ");
		forcaRobo1 = ler.nextInt();

		System.out.println("Qual a força do robô 2 de 0 a 100 ? ");
		forcaRobo2 = ler.nextInt();

		for (int i = 0; i >= 4; i++) {
			System.out.println(" Rodada " + i + ":");

			if (forcaRobo1 > forcaRobo2) {
				System.out.println("Robô 1 vence a rodada");
				forcaRobo1++;
			} else if (forcaRobo2 > forcaRobo1) {
				System.out.println("Robô 2 vence a rodada");
				forcaRobo2++;
			} else {
				System.out.println("Empate");
			}
		}
		System.out.println("Robô 1: " + forcaRobo1);
		System.out.println("Robô 2: " + forcaRobo2);

		if (forcaRobo1 > forcaRobo2) {
			System.out.println("Robô 1 é o campeão");
		} else if (forcaRobo2 > forcaRobo1) {
			System.out.println("Robô 2 é o campeão");
		} else {
			System.out.println("A batalha empatou ");
		}

		ler.close();

	}

}
