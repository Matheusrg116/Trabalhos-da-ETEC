package Lista_G;

import java.util.Scanner;

public class G1 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);

	int codigo;
	
	System.out.println("Digite o código de erro: ");
	codigo = sc.nextInt();
	switch (codigo) {
	case 1:
		System.out.println("Identificador Inválido");
		break;
	case 2:
		System.out.println("Esperando Número Inteiro");
		break;
	case 3:
		System.out.println("Tipo de Dado Indefinido");
		break;
	case 4:
		System.out.println("Parâmetro Incorreto");
		break;
	case 5:
		System.out.println("Memória Insuficiente");
		default:
			System.out.println("Código de erro não encontrado!");
			
		
		
	}
}
}