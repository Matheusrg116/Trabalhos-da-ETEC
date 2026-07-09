package Lista_G;

import java.util.Scanner;

public class G2 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

	int codigo;
	
	System.out.println("Digite o código de departamento ");
	codigo = sc.nextInt();
	switch (codigo) {
	case 10:
		System.out.println("Expedição");
		break;
	case 20:
		System.out.println("Recursos Humanos");
		break;
	case 30:
		System.out.println("Logística");
		break;
	case 40:
		System.out.println("Contabilidade");
		break;
	case 50:
		System.out.println("Departamento Pessoal");
		break;
	case 60:
		System.out.println("informática");
		break;
		
		default:
			System.out.println("Departamento não encontrado!");
	break;
	}
	}
}
