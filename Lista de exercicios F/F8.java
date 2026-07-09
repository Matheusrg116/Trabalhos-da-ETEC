package Lista_F;

import java.util.Scanner;

public class F8 {
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int A, B, C ;
		
		System.out.println("Escreva primeiro numero");
		A = sc.nextInt();
		
		System.out.println("Escreva segundo numero");
		B = sc.nextInt();
		
		System.out.println("Escreva terceiro numero");
		C = sc.nextInt();
		
		if (A> B && A> C) {
			if(B> C) {
				System.out.println(" a ordem em crecente é: " + C  + " , "+ B  + " , "+ A);
			}
			else {
				System.out.println(" a ordem em crecente é: "  + " , "+ B + C  + " , "+ A);
			}
			
		}
		
		if (B> C && B> A) {
			if(A> C) {
				System.out.println(" a ordem em crecente é: " + C +" , "+ A + " , "+ B);
			}
			else {
				System.out.println(" a ordem em crecente é: " + A  + " , "+ C + " , "+ B);
			}
			
		}
		
		if (C> B && C> A) {
			if(A> B) {
				System.out.println(" a ordem em crecente é: " + B  + " , "+ A  + " , "+ C);
			}
			else {
				System.out.println(" a ordem em crecente é: " + A  + " , "+ B  + " , "+ C);
			}
			
		}
		
		
	}
}

		