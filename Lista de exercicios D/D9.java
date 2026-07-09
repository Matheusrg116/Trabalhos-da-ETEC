package Lista_D;

import java.util.Scanner;

public class D9 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double Cd, Sl, R;
		
		System.out.println("Digite seu codigo");
		Cd = sc.nextDouble();
		
		if (Cd > 3 || Cd < 1) {
			
			System.out.println("Algo está errado");
		}
		
		
		if (Cd == 1 || Cd == 2 || Cd == 3) {
			
			System.out.print("Digite seu salario atual");
			Sl = sc.nextDouble();
			
			
			if (Cd == 3) {
				
				R = Sl * (15.0/100);
				
				System.out.println("Seu novo salari é " + R);
				
				System.out.println("Informações: " + Cd + " Analista " + (Sl + R));
			}
			
			
			if (Cd == 2) {
				
			
				R = Sl * (10.0/100);
				
				System.out.println("Seu novo salari é " + R);
				
				System.out.println("Informações: " + Cd + " Programador " +(Sl + R));
			}
			
			
			if (Cd == 1) {
				
				R = Sl * (5.0/100);
				
				System.out.println("Seu novo salari é " + R);
				
				System.out.println("Informações: " + Cd + " Operador " + (Sl + R));
			}
			
               

		}
	}
}
			
			
			
		
		
	
		


