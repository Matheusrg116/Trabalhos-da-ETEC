package Lista_A;


import java.util.Scanner;

public class A6
{
    public static void main(String[] args) {
    	
        Scanner sc = new Scanner(System.in);
        int horas_trabalho, valor_hora, percentual_desconto, salario_bruto, total_desconto, salario_liquido;

        System.out.println("Digite as horas trabalhadas no mês: ");
        horas_trabalho = sc.nextInt();

        System.out.println("Digite o valor da hora trabalhada: ");
        valor_hora = sc.nextInt();

        System.out.println("Digite o percentual de desconto: ");
        percentual_desconto = sc.nextInt();

        salario_bruto = horas_trabalho * valor_hora; 
        
        total_desconto = (percentual_desconto / 100) * salario_bruto;
        
        salario_liquido = salario_bruto - total_desconto;

        System.out.println("Salário Bruto: " + salario_bruto);
        
        System.out.println("Total de Desconto: " + total_desconto);
        
        System.out.println("Salário Líquido: " + salario_liquido);
    }
}
