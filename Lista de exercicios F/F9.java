package Lista_F;

import java.util.Scanner;

public class F9 {
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n1 ;
		
		System.out.println("Digite um numero para ver se ele é divisível por 4 e 5");
		n1 = sc.nextInt();
		
		if (n1 % 4 == 0 && n1 % 5 == 0) {
			
			System.out.println(n1 + " É divisivel por 4 e 5");
			
		}
		else {
			
			System.out.println(n1 + " Não é divisivel por 4 e 5");
		}
	}
}
		