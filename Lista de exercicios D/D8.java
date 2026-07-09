package Lista_D;

import java.util.Scanner;

public class D8 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double n1, n2, R;
		
		System.out.println("Escreva um numero");
		n1= sc.nextDouble();
		
		System.out.println("Escreva outro numero");
		n2= sc.nextDouble();
		
		if (n1 > n2) {
			R =  n1/n2;
			System.out.println("Resultado da divisão " + R);
		}
		
		if (n1< n2) {
			R=n2/n1;
			System.out.println("Resultado da divisão " + R);
		}
	}


}
