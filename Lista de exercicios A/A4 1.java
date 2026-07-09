package Lista_A;


import java.util.Scanner;

public class A4 {
	
    public static void main(String[] args) {
    	
        Scanner sc= new Scanner(System.in);
        int volume,raio,altura;

        System.out.println("Digite o raio da lata de óleo: ");
        raio = sc.nextInt();

        System.out.println("Digite a altura da lata de óleo: ");
        altura = sc.nextInt();

      volume = (int) (3.14159 * (raio * 2)* altura);
      
        System.out.println("O volume da lata de óleo é: " + volume);
    }
}
