package Lista_F;

import java.util.Scanner;

public class F4 {
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
int n1, n2, n3, n4, media, exame, limite;
		
		System.out.println("Diga sua primeira nota");
		n1 = sc.nextInt();
		
		if (n1> 10 || n1<0) {
			System.out.println("Algo esta errado");
		}
		
		System.out.println("Diga sua segunda nota");
		n2 = sc.nextInt();
		
		if (n2> 10 || n2<0) {
			System.out.println("Algo esta errado");
		}
		
		System.out.println("Diga sua terceira nota");
		n3 = sc.nextInt();
		
		if (n3> 10 || n3<0) {
			System.out.println("Algo esta errado");
		}
		
		System.out.println("Diga sua quarta  nota");
		n4 = sc.nextInt();
		
		if (n4> 10 || n4<0) {
			System.out.println("Algo esta errado");
		}
		
		
		media = (n1 + n2 + n3 + n4) / 4;
		
		if (media > 7 && media <= 10) {
            System.out.println("Parabéns, você passou com:  " + media);
            }
		
		if (media<= 7) {
			
			System.out.println("Fale sua nota do exame sua meida é:  " + media);
			exame = sc.nextInt();
			
			 if(exame>10 || exame<0) {
				 System.out.println("algo está errado");
			 }
			 else {
				 media = (n1 + n2 + n3 + n4 + exame) / 5;
					
					if (media>= 5 && media<= 10) {
						
						System.out.println("Parabéns, você passou com:  " + media);
					}
					else if(media<10 && media>0){
						
						System.out.println("Você foi reprovado " + media);
					}
			 }
		}
	}
}
					
			

		
  
	
