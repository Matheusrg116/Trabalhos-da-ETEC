package Lista_F;

import java.util.Scanner;

public class F7 {
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double X, Y, Z ;
				
		
		System.out.println("Escreva o lado Z do triangulo ");
		Z = sc.nextDouble();
		
		System.out.println("Escreva o lado X do triangulo ");
		X = sc.nextDouble();
		
		System.out.println("Escreva o lado Y do triangulo ");
		Y = sc.nextDouble();
		
		if (X == Y && X == Z && Y == Z) {
			
			System.out.println("O triangulo é: Equilátero");
		}
		
		else if (X == Y || X == Z || Y == Z ) {
			
			System.out.println("O triangulo é: Isósceles");
		}
		
		else if(X != Y || X != Z || Y != Z ) {
			
			System.out.println("O triangulo é: Escaleno");
		}
		
		
		
	}
}

		
		