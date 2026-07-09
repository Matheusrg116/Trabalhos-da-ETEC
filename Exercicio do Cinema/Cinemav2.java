package TPA;
import java.util.InputMismatchException;
import java.util.Scanner;
import javax.swing.JOptionPane;

import javax.management.JMRuntimeException;
public class Cinemav2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
//-------------------------------------------------------------------------------------------------------------------------------------------				
		int poltronas[] = new int[100];
		String poltronasEscolidas[] = new String [100];
		
		
		boolean sair = false, mudarSeção = true;
		
		String escolha;
		
		int qIngressosInteiro,qIngressosMeia = 0 , lugaresNVendidos = 0, ingressosTotal, escolhaPoltrona = -1, qPoltronas = 0;
		
		double  valorMeiaTotal = 0, valorInteiraTotal = 0, valorTotal = 0,percentualTLVendidos = 0, percentualLVendidosInteira = 0, percentualLVendidosMeia = 0;
		double percentualVVendidoInteira = 0, percentualVVendidoMeia = 0, percentualLNVendidos = 0, qIngressosInteiroTotal = 0, qIngressosMeiaTotal = 0, qPoltronasTotal = 0;
		
		
//-------------------------------------------------------------------------------------------------------------------------------------------				
			
			while (sair != true) {
				try {
				System.out.println("Quantas ingressos?");
				qIngressosInteiro = sc.nextInt();
				
				System.out.println("tem meia(Sim ou Não) ?");
				escolha = sc.next();
				
				
				if (escolha.equals("Sim")) {
					System.out.println("quantas entradas meia tem?");
					qIngressosMeia = sc.nextInt();
					
					if (qIngressosMeia >qIngressosInteiro) {
						System.out.println("erro");
						continue;
					}
					
					
					else if(qIngressosMeia == qIngressosInteiro) {
						qIngressosInteiro = 0;				
					}
					else {
						qIngressosInteiro = qIngressosInteiro - qIngressosMeia; 
					}
				}
				
				ingressosTotal = qIngressosInteiro + qIngressosMeia;
				
	//-------------------------------------------------------------------------------------------------------------------------------------------					
				for(int rep = 0; rep<100; rep++) {
					
					if (poltronas[rep] == 2 ) {
						poltronasEscolidas[rep] = ((rep+1) +" Poltrona ocupada  ");
					}
					else {
						poltronasEscolidas[rep] = ((rep+1) +" Poltrona vazia  ");
					}
				}
				
				System.out.println("quantas poltronas?");
				qPoltronas = sc.nextInt();
				
				if(qPoltronas>ingressosTotal) {
					qPoltronas = ingressosTotal;
				}
				
	//-------------------------------------------------------------------------------------------------------------------------------------------					
				for(int rep = 0; rep<qPoltronas; rep++) {
					if (rep == 0) {
						System.out.println("Você que ver a lista de poltronas disponiveis(Sim ou Não) ?");
						escolha = sc.next();
						System.out.println("-------------------------------------------------------------------------------");
						for(int rep1 = 0; rep1 < 100 ;rep1++) {
							if (escolha.equals("Sim")) {
								System.out.println(poltronasEscolidas[rep1]);
								System.out.println("-------------------------------------------------------------------------------");
							}
						}
					}
					System.out.println("");
					System.out.println("fale a "+(rep+1)+"º poltrona");
					escolhaPoltrona = sc.nextInt();
					
					int NumeroPoltrona = escolhaPoltrona - 1;
					
					if (NumeroPoltrona >= 0 && NumeroPoltrona < 100 && poltronas[NumeroPoltrona] !=2) {
						poltronas[NumeroPoltrona] = 2;
					} else {
						System.out.println("Poltrona inválida ou já ocupada. Escolha outra.");
						rep--; 
					}
				}
	//-------------------------------------------------------------------------------------------------------------------------------------------			
				for(int rep = 0; rep < 100 ;rep++) {
					
					if (poltronas[rep] == 2 ) {
						poltronasEscolidas[rep] = ((rep+1) +" Poltrona ocupada  ");
					}
					else {
						poltronasEscolidas[rep] = ((rep+1) +" Poltrona vazia  ");
					}
				}
				
	
				qIngressosInteiroTotal += qIngressosInteiro;
				qIngressosMeiaTotal += qIngressosMeia;
				qPoltronasTotal += qPoltronas;
	
				valorMeiaTotal = 15 * qIngressosMeiaTotal; 
				valorInteiraTotal = 30 * qIngressosInteiroTotal;
				valorTotal = valorMeiaTotal + valorInteiraTotal;
				lugaresNVendidos = (int) (100 - qPoltronasTotal);
	
				percentualTLVendidos = (qPoltronasTotal * 100.0) / 100;
				percentualLVendidosInteira = (qIngressosInteiroTotal * 100.0) / 100;
				percentualLVendidosMeia = (qIngressosMeiaTotal * 100.0) / 100;
				percentualLNVendidos = (lugaresNVendidos * 100.0) / 100;
				percentualVVendidoInteira = (valorInteiraTotal * 100.0) / valorTotal;
				percentualVVendidoMeia = (valorMeiaTotal * 100.0) / valorTotal;
	
				System.out.println("Você que ver a lista de poltronas novamente(Sim ou Não) ?");
				escolha = sc.next();
				System.out.println("-------------------------------------------------------------------------------");
				for(int rep1 = 0; rep1 < 100 ;rep1++) {
					if (escolha.equals("Sim")) {
						System.out.println(poltronasEscolidas[rep1]);
						System.out.println("-------------------------------------------------------------------------------");
					}
				}
				System.out.println("");
				System.out.println("Você que sair (Sim ou Não) ?");
				escolha = sc.next();
	
				if (escolha.equals("Sim")) {
					sair = true;
				System.out.println("");
				System.out.print("Mudar a seção?(Sim ou Não)? ");	
				escolha = sc.next();
				if (escolha.equals("Sim")) {
					
				}
				}
			}
				catch (InputMismatchException | NumberFormatException | ArithmeticException e) {
			        System.out.println("Digite o que foi pedido");
			        sc.nextLine();
			    }
//-------------------------------------------------------------------------------------------------------------------------------------------
		
		if (sair == true) {
			System.out.println("quantidade de poltronas vendidas: " + qPoltronasTotal);
			System.out.println("quantidade de poltronas não vendidas: " + lugaresNVendidos);
			System.out.println("Valor vendido em meia-entrada: " + valorMeiaTotal);
			System.out.println("Valor vendido em inteira: " + valorInteiraTotal);
			System.out.println("Valor total de vendas: " + valorTotal);
			System.out.println("Percentual geral de lugares vendidos: " + percentualTLVendidos + "%");
			System.out.println("Percentual de lugares vendidos em inteira: " + percentualLVendidosInteira + "%");
			System.out.println("Percentual de lugares vendidos em meia-entrada: " + percentualLVendidosMeia + "%");
			System.out.println("Percentual de lugares não vendidos: " + percentualLNVendidos + "%");
			System.out.println("Percentual do valor vendido em inteira: " + percentualVVendidoInteira + "%");
			System.out.println("Percentual do valor vendido em meia-entrada: " + percentualVVendidoMeia + "%");
		}
	}
}
}