package revisão;

import java.util.Random;

public class Aventura_Dragão {

	public static void main(String[] args) {
		Random random = new Random();
		int vida = 100;
		do {

			System.out.println("O dragão irá atacar!");
			int dano = random.nextInt(15) + 5;
			System.out.println("Ele lhe causou " + dano + " de dano!");
			vida = vida - dano;
			System.out.println("Sua vida restante é: " + vida);

		} while (vida > 0);
		System.out.println("Você foi derrotado!");
	}

}