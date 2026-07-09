package Lista_D;

import java.util.Scanner;

public class D1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double n1,n2;
		
		System.out.println("Digite o primeiro numero");
		n1=sc.nextDouble();
		
		System.out.println("Digitar o segundo numero");
		n2 =sc.nextDouble();
		
		if (n1 > n2) {
			System.out.println(n1 + " É maior que a numero " + n2 );
		}
		
		if (n1 < n2) {
			System.out.println(n2 + " É maior que o numero " + n1);
		}
		
		if (n1 == n2) {
			System.out.println("numero um é igual ao segundo numero");
		
		}
			
			
		
		
				
	}
	}
	
