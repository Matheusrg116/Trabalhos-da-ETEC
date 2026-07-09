package Lista_G;

import java.util.Scanner;

public class G3 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

	int codigo, salario, reajuste, novo_salario;
	
	System.out.println("Digite o código de departamento ");
	codigo = sc.nextInt();
	
	System.out.println("Digite seu salario");
	salario = sc.nextInt();
	
	switch (codigo) {
	case 5:
		reajuste = salario / 100 * 5;
		novo_salario = salario + reajuste;
		System.out.println("seu salario teve um reajuste de 5% " + novo_salario );
		break;
		
	case 15:
		reajuste = salario / 100 * 10;
		novo_salario = salario + reajuste;
		System.out.println("seu salario teve um reajuste de 10% " + novo_salario );
		break;
		
	case 20:
		reajuste = salario / 100 * 15;
		novo_salario = salario + reajuste;
		System.out.println("seu salario teve um reajuste de 15% " + novo_salario );
		break;
		
	case 25:
		reajuste = salario / 100 * 20;
		novo_salario = salario + reajuste;
		System.out.println("seu salario teve um reajuste de 20% " + novo_salario );
		break;
		
	case 30:
		reajuste = salario / 100 * 25;
		novo_salario = salario + reajuste;
		System.out.println("seu salario teve um reajuste de 25% " + novo_salario );
		break;
		
	case 35:
		reajuste = salario / 100 * 30;
		novo_salario = salario + reajuste;
		System.out.println("seu salario teve um reajuste de 30% " +novo_salario );
		break;
		
		default:
			System.out.println("Departamento não encontrado!");
	break;
	}
	}
}

