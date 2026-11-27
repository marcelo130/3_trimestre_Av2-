import java.util.Scanner;

public class ControleFinanceiro {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
    
        System.out.println("Digite seu salario:");
        double salario = scanner.nextDouble();
        scanner.nextLine();
    

        System.out.println("Salario informado: " + salario);
        System.out.println("Digite o nome da receita:");
        String descricao = scanner.nextLine();

    } 

} 
