package revisão;

import java.util.Random;

public class torneio_luta {

	  public static void main(String[] args) {

	        int vida1 = 100;
	        int vida2 = 100;

	        Random random = new Random();
	        
	        System.out.println("Personagem 1 VS Personagem 2");

	        do {
	            int golpe1 = random.nextInt(21);
	            int golpe2 = random.nextInt(21);

	            vida2 -= golpe1;
	            
	            vida1 -= golpe2;

	            System.out.println("Personagem 1 deu " + golpe1 + " de dano.");
	            System.out.println("Personagem 2 deu " + golpe2 + " de dano.");
	            System.out.println("Vida do Personagem 1: " + vida1);
	            System.out.println("Vida do Personagem 2: " + vida2);

	        } while (vida1 > 0 && vida2 > 0);

	        if (vida1 <= 0 && vida2 <= 0) {
	            System.out.println("Empate, pois os dois perderam ao mesmo tempo");
	        } else if (vida1 <= 0) {
	            System.out.println("Personagem 2 venceu!");
	        } else {
	            System.out.println("Personagem 1 venceu!");
	        }
	    }
	}