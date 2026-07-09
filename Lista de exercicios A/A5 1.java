package Lista_A;


import java.util.Scanner;

public class A5 {
	
    public static void main(String[] args) {
    	
        Scanner sc = new Scanner(System.in);
        int preco,desconto,preco_vista;

        System.out.println("Digite o preço do produto: ");
        preco = sc.nextInt();

         desconto = (preco / 100) * 10;
         
         preco_vista = (preco - desconto);

         System.out.println ("Preço bruto:" + preco);
        
        System.out.println("Desconto:" + desconto);
         
        System.out.println("Preço à vista:" + preco_vista);
    }
}
