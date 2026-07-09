package Lista_D;

import java.util.Scanner;

public class D7 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double N;
		
		System.out.println("Escreva um numero");
		N=sc.nextDouble();
		
		if (N> 10) {
			System.out.println(N + " E maior que 10");
		}
		
		if (N< 5) {
			System.out.println(N + " E menor que 5");
		}
		
		if (N>= 5 && N<= 10) {
			System.out.println("Ele está entre 5 e 10");
		}
		
	}

}
