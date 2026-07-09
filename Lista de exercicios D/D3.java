package Lista_D;

import java.util.Scanner;

public class D3 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double codigo ;
		
		System.out.println("Qual é o seu codigo ");
		codigo=sc.nextDouble();
		
		if (codigo > 4) {
			System.out.println("Codigo invalido");
			
		}
		
		if (codigo < 1) {
			System.out.println("Codigo invalido");
			
		}
		
		String cd1 = "Expedição";
		String cd2 = "Recursos humanos ";
		String cd3 = "logistica";
		String cd4 = "contabilidade";
		
		if (codigo==1) {
			System.out.println(cd1);
		}
		
		if (codigo==2) {
			System.out.println(cd2);
		}
		
		if (codigo==3) {
			System.out.println(cd3);
		}
		
		if (codigo==4) {
			System.out.println(cd4);
		}

	}
		

}
