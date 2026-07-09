package Lista_D;

import java.util.Scanner;

public class D2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double n1;
		
		System.out.println("Digite o primeiro numero");
		n1=sc.nextDouble();
		
		
		if (n1 > 100) {
			System.out.println(n1 + " É maior que a numero 100" );
		}
		
		if (n1 < 100) {
			System.out.println(n1+"É menor que 100");
		}
		
	}
}
		