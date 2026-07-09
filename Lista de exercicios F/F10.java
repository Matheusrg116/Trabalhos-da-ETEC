package Lista_F;

import java.util.Scanner;

public class F10 {
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int n1, n2, n3, n4, n5, maior, menor;
		
		maior=0;
		menor=0;
		
		System.out.println("digite primeiro numero");
		n1 = sc.nextInt();
		
		System.out.println("digite segundo numero");
		n2 = sc.nextInt();
		
		System.out.println("digite terceiro numero");
		n3 = sc.nextInt();
		
		System.out.println("digite quarto numero");
		n4 = sc.nextInt();
		
		System.out.println("digite quinto numero");
		n5 = sc.nextInt();
		
		if (n1> n2 && n1> n3 && n1> n4 && n1> n5) {
			
			maior = n1;
		}
		else if (n2> n1 && n2> n3 && n2> n4 && n2> n5) {
			
			maior = n2;
			
		}
		else if (n3> n1 && n3> n2 && n3> n4 && n3> n5) {
			
			maior = n3;
			
		}
		else if (n4> n1 && n4> n2 && n4> n3 && n4> n5) {
			
			maior = n4;
			
		}
		else if (n5> n1 && n5> n2 && n5> n3 && n5> n4) {
			
			maior = n5;
			
		}
		
		
		
		if (n1< n2 && n1< n3 && n1< n4 && n1< n5) {
			
			menor = n1;
		}
		else if (n2< n1 && n2< n3 && n2< n4 && n2< n5) {
			
			menor = n2;
			
		}
		else if (n3< n1 && n3< n2 && n3< n4 && n3< n5) {
			
			menor = n3;
			
		}
		else if (n4< n1 && n4< n2 && n4< n3 && n4< n5) {
			
			menor = n4;
			
		}
		else if (n5< n1 && n5< n2 && n5< n3 && n5< n4) {
			
			menor = n5;
			
		}
		
		System.out.println("O maior numero é: " + maior);
		
		System.out.println("O menor numero é: " + menor);
		
		
		
		
	}
}
		