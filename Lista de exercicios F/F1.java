package Lista_F;

import java.util.Scanner;

public class F1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int CD ;
		
		System.out.println("Escreva seu codigo");
		CD = sc.nextInt();
		
		if (CD == 10 || CD == 12 || CD == 14) {
			
			if (CD == 10){
				System.out.println("Seu codigo é: " + CD + " Seu departamento é: Contabilidade");
			}
			if (CD == 12){
				System.out.println("Seu codigo é: " + CD + " Seu departamento é: Almoxarifado");
			}
			if (CD == 14){
				System.out.println("Seu codigo é: " + CD + " Seu departamento é: Infomatica");
			}
			
			else {
				System.out.print("Algo de errado");
			}
				
		}
	}
}