package Lista_A;


import java.util.Scanner;

public class A3 {
	
    public static void main(String[] args) {
    	
    	Scanner sc = new Scanner(System.in);
		int celsius, convercao ;
    	
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a temperatura em graus Celsius: ");
        celsius= sc.nextInt();
        
       convercao = (9 * celsius + 160) / 5;
        
        System.out.printf("A temperatura em Fahrenheit é: " + convercao );
    }
}


	    



