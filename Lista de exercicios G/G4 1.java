
package Lista_G;
import java.util.Scanner;

public class G4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a idade da criança: ");
        int idade = input.nextInt();

        // Variável para armazenar a categoria
        String categoria = "";

        // Classificação usando switch
        switch (idade) {
            case 6: case 7: case 8:
                categoria = "Dente de Leite";
                break;
            case 9: case 10: case 11:
                categoria = "Pré-Mirim";
                break;
            case 12: case 13:
                categoria = "Mirim";
                break;
            case 14: case 15:
                categoria = "Infantil";
                break;
            case 16: case 17:
                categoria = "Juvenil";
                break;
            case 18: case 19: case 20:
                categoria = "Juniores";
                break;
            default:
                categoria = "Idade fora das categorias disponíveis!";
                break;
        }

     
        System.out.println("A criança é da categoria: " + categoria);

        input.close();
    }
}


