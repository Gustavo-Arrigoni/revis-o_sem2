package revisão;

import java.util.Scanner;

public class Nerd {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);
		int pontos = 0;

		System.out.println("Qual o nome da organização que Joel matou para salvar Ellie em The Last of Us?");
		System.out.println("1 - Vagalumes");
		System.out.println("2 - Mariposas");
		System.out.println("3 - Umbrella");
		System.out.println("4 - Saurideos");
		System.out.println("Resposta: ");
		int resposta1 = ler.nextInt();
		if (resposta1 == 1) {
			System.out.println("Muito bem! Resposta Correta");
			pontos = pontos + 1;
		} else {
			System.out.println("Resposta errada");
		}
		System.out.println("");
		System.out.println("Qual o nome do protagonista de Bleach?");
		System.out.println("1 - Orihime");
		System.out.println("2 - Ichigo");
		System.out.println("3 - Ulquiorra");
		System.out.println("4 - Urahara");
		System.out.println("Resposta: ");
		int resposta2 = ler.nextInt();
		if (resposta2 == 2) {
			System.out.println("Muito bem! Resposta Correta");
			pontos = pontos + 1;
		} else {
			System.out.println("Resposta errada");
		}
		System.out.println("");
		System.out.println("Qual o nome da Zampakutou do Urahara?");
		System.out.println("1 - Zangetsu");
		System.out.println("2 - Zabimaru");
		System.out.println("3 - Benihime");
		System.out.println("4 - Sakanade");
		System.out.println("Resposta: ");
		int resposta3 = ler.nextInt();
		if (resposta3 == 3) {
			System.out.println("Muito bem! Resposta Correta");
			pontos = pontos + 1;
		} else {
			System.out.println("Resposta errada");
		}
		System.out.println("Parabéns, sua pontuação foi: " + pontos + " pontos");
		ler.close();

	}
}