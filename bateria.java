package revisão;

public class bateria {

public static void main(String[] args) {
        
        int bateria = 100;  
        int minutos = 0;    

        while (bateria > 0) {
            bateria -= 7;    
            minutos++;       
        }

        System.out.println("A bateria acabou depois de " + minutos + " minutos de TikTok");
    }
}