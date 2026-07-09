package Lista_A;

import java.util.Scanner;

public class A7{
    public static void main(String[] args) {
    	
        Scanner sc = new Scanner(System.in);
        int tempo, velocidade,litros_usados, distancia;

        System.out.println("Digite o tempo gasto na viagem (em horas): ");
        tempo = sc.nextInt();

        System.out.println("Digite a velocidade média (em km/h): ");
        velocidade = sc.nextInt();

        distancia = tempo * velocidade;
        litros_usados = distancia / 12;

        System.out.println ("Velocidade média: " + velocidade);
        
        System.out.println ("Tempo gasto na viagem: " + tempo);
        
        System.out.println ("Distância percorrida: " + distancia);
        
        System.out.println ("Quantidade de litros utilizados: " + litros_usados);
    }
}
