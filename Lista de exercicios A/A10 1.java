package Lista_A;

import java.util.Scanner;

public class A10{
	
    public static void main(String[] args) {
    	
        Scanner sc = new Scanner(System.in);
        int A, B, temp;

        System.out.print("Digite o valor de A: ");
        A = sc.nextInt();

        System.out.print("Digite o valor de B: ");
        B = sc.nextInt();

        // Troca dos valores
        
       temp = A;
        A = B;
        B = temp;

        System.out.println ("A: " +A);
        
        System.out.println ("B: " +B);
        
        
    }
}

