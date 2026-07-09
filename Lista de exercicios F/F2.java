package Lista_F;

import java.util.Scanner;

public class F2 {
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int Idade;
		
		System.out.println("Qual sua idade");
		Idade = sc.nextInt();
		
		if (Idade< 6 || Idade> 20) {
			
			System.out.println("Desculpa vc não atende aos nossos requisitos");
		}
		else {
			
			if (Idade >= 6 && Idade<= 8 ) {
				System.out.println("Sua categoria é: Dente de Leite");
			}
			
			if (Idade>= 9 && Idade<= 11) {
				System.out.println("Sua categoria é: Pré-Mirim");
			}
			
			if (Idade>= 12 && Idade<=13) {
				System.out.println("Sua categoria é: Mirim");
			}
			
			if (Idade>= 14 && Idade<=15) {
				System.out.println("Sua categoria é: Infantil");
			}
			
			if (Idade>= 16 && Idade<=17) {
				System.out.println("Sua categoria é: Juvenil");
			}
			
			if (Idade>= 18 && Idade<=20) {
				System.out.println("Sua categoria é: Juniores");
			}
		}
		
	}

}
