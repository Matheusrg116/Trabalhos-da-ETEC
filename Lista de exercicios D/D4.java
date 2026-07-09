package Lista_D;

import java.util.Scanner;

public class D4{
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double n1, n2, diferença;
		
		System.out.println("Digite o primeiro numero");
		n1= sc.nextDouble();
		
		System.out.println("Digite o segundo numero");
		n2=sc.nextDouble();
		
		diferença=n1-n2;
		
		if(n1==n2) {
			System.out.println("Os numeros não apresentam diferenças");
		}
		
		if(n1!=n2) {
		System.out.println("a diferença é "+ diferença);
		}
		
	}
}
		
		