package revisão;

import java.util.Scanner;

public class Bot_Amor {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		String resposta;
		System.out.println("Você é legal ? ");
		resposta = ler.nextLine();
		if (resposta.equalsIgnoreCase("Sim")) {
			System.out.println("Você é um bombonzinho");
		} else {
			System.out.println("Todo mundo tem seus dias ");
		}
		ler.close();

	}

}
