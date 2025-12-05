package revisão;

import java.util.Random;

public class Dado {

	public static void main(String[] args) {

		Random random = new Random();
		int tentativas = 0;
		int resultado;
		do {
			int dado = random.nextInt(6) + 1;
			System.out.println("A face do dado foi " + dado);
			resultado = dado;
			tentativas = tentativas +1;
		} while (resultado != 6);
		System.out.println("Você tirou 6 após " + tentativas + " tentativas!");
		
	}

}
