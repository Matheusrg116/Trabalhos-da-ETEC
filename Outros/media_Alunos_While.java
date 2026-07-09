package médias_alunos;

import java.util.Scanner;

public class media_Alunos_While {
	static public void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		
		int qAlunos, alunos_Ap = 0,alunos_Rp = 0;
		double Soma_m = 0, Media_S, maior_media = 0, menor_media = 100;
		
		System.out.println("Quantos alunos á nesta turma");
		qAlunos = sc.nextInt();
		
		double media_Aluno[] = new double [qAlunos];
		

		
		for(int alunos = 0; alunos < media_Aluno.length; alunos++ ) {
			
			double N1, N2, soma;
			
			System.out.println("-----------------------------------------------------------------------------");
			System.out.println("Aluno numero "+ (alunos + 1));
			System.out.println("");
			System.out.println("Fale a 1° nota");
			N1 = sc.nextDouble();
			
			System.out.println("Fale a 2° nota");
			N2 = sc.nextDouble();
			
			soma = N1 + N2;
			
			media_Aluno [alunos] = (soma/2);
			
			Soma_m = (Soma_m + media_Aluno[alunos]);
			
			System.out.println("A media do aluno é " + media_Aluno[alunos]);
			
			if ((soma/2) >= 5) {
				alunos_Ap++;
			}else {
				alunos_Rp++;
			}
			
			if (media_Aluno[alunos]> maior_media) {
				maior_media = media_Aluno[alunos];
			}
			else if (media_Aluno[alunos] < menor_media) {
				menor_media = media_Aluno[alunos];
			}
			
		}
		
		Media_S = (Soma_m /qAlunos);
		
		int Aluno_M =0, Aluno_m = 0, alunosAcima = 0, alunosAbaixo = 0;
		String repetiçãomaior = "", repetiçãomenor = "";
		
		for (int aluno = 0; aluno < media_Aluno.length; aluno++) {
			
			
			
			if (media_Aluno[aluno] > Media_S) {
				repetiçãomaior +=(aluno +1 + ", ");
				
			}
			else if (media_Aluno[aluno] < Media_S) {
				repetiçãomenor +=(aluno +1 + ", ");
				
			}
			 if (media_Aluno[aluno] >= Media_S) {
			      	alunosAcima++;
			 } else {
				 	alunosAbaixo++;
			 }
		
		}
		
		double perAcima = (alunosAcima/(double)qAlunos)*100;
		double perAbaixo = (alunosAbaixo/(double)qAlunos)*100;
		double por_Apr = (alunos_Ap/(double)qAlunos)*100;
		double por_Rep = (alunos_Rp/(double)qAlunos)*100;
		
		System.out.println("-----------------------------------------------------------------------------");
		System.out.println("A media da sala é " + Media_S);
		
		System.out.println("Alunos que tiveram a maior media da " + repetiçãomaior);
		System.out.println("Alunos que tiveram a menor media da sala " + repetiçãomenor);
		
		System.out.println("A quantidade de alunos Aprovado nesta sala é " + alunos_Ap );
		System.out.println("A quantidade de alunos reprovados nesta sala é " + alunos_Rp );
		
		System.out.println("porcentagem de alunos aprovados é de " + por_Apr + "%");
		System.out.println("porcentagem de alunos aprovados é de " + por_Rep + "%");
		
		System.out.println("O aluno que teve a maior media da sala " + maior_media);
		System.out.println("O aluno que teve a menor media da sala " + menor_media);
		
		System.out.println("o percentual de alunos acima da media da sala " + perAcima + "%");
		System.out.println("o percentual de Alunos abaixo da media da sala " + perAbaixo + "%");
	}
	
	

}
