package Lista_D;

import java.util.Scanner;

public class D5{
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int A,B,C;
		
		System.out.println("Digite um valor A");
		A = sc.nextInt();
		
		System.out.println("Digite um valor B");
		B = sc.nextInt();
		
		System.out.println("Digite um valor C");
		C = sc.nextInt();
		
		if (A< B && A< C) {
			
			if (C< B) {
				System.out.println(A + "," + C + "," + B);
			}
			
			if (B< C) {
				System.out.println(A + "," + B + "," + C);
				
			}
		}
		
		if(B< A && B< C) {
			if(C< A) {
				System.out.println(B + "," + C + "," + A);
			}
			
			if(A< C) {
				System.out.println(B + "," + A + "," + C);
			}
		}
		
		if(C< A && C< B) {
			if(B<A) {
				System.out.println(C + "," + B + "," + A);
			}
			if(A<B) {
				System.out.println(C + "," + A + "," + B);
			}
		}
		
		
		
		
	}
}
