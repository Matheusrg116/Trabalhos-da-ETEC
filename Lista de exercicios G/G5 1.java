
package Lista_G;
import java.util.Scanner;

public class G5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a idade da criança: ");
        int idade = sc.nextInt();

       

        switch (idade) {
            case 6: case 7: case 8:
            	System.out.println("A criança é da categoria: Dente de leite");
                break;
                
            case 9: case 10: case 11:
            	System.out.println("A criança é da categoria: Pré-Mirim");
                break;
                
            case 12: case 13:
            	System.out.println("A criança é da categoria: Mirim");
                break;
                
            case 14: case 15:
            	System.out.println("A criança é da categoria: Infantil");
                break;
                
            case 16: case 17:
            	System.out.println("A criança é da categoria: Juvenil");
                break;
                
            case 18: case 19: case 20:
            	System.out.println("A criança é da categoria: Juniores");
                break;
            default:
            	System.out.println("Idade fora das categorias disponíveis!");
      
                break;
        }

     
    }
}