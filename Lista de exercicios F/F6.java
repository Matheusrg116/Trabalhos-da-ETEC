package Lista_F;

import java.util.Scanner;

public class F6 {
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		double codigo, salario, R, SA;
		
		System.out.println("Fale seu codigo");
		codigo = sc.nextDouble();
		
		if (codigo<1 || codigo>4){
			System.out.println("Algo esta errado");
		}
		
		else {
			System.out.println("Fale seu salario");
			salario = sc.nextInt();
			
			if (codigo == 1) {
				
				R = salario*(5.0/100);
				SA = R + salario;
				System.out.println("Sua função é: Operador");
				System.out.println("Seu salario teve um reajuste de 5% saindo de: " + salario +" para " + SA);
			}
			
            if (codigo == 2) {
				
				R = salario*(10.0/100);
				SA = R + salario;
				System.out.println("Sua função é: Programador");
				System.out.println("Seu salario teve um reajuste de 10% saindo de: " + salario +" para " + SA);
			}
            
            
            if (codigo == 3) {
				
				R = salario*(15.0/100);
				SA = R + salario;
				System.out.println("Sua função é: Analista");
				System.out.println("Seu salario teve um reajuste de 15% saindo de: " + salario +" para " + SA);
			}
            
              
            if (codigo == 4) {
				
				R = salario*(25.0/100);
				SA = R + salario;
				System.out.println("Sua função é: Gerente ");
				System.out.println("Seu salario teve um reajuste de 25% saindo de: " + salario +" para " + SA);
			}
            
            
            
           	
		}
			

	}
}
