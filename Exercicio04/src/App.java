import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        Scanner sc = new Scanner(System.in);

        double salario, resp;

        // Entrada de dados

        System.out.printf("Digite o salário do funcionário: ");
        salario=Double.parseDouble(sc.nextLine());

        resp = salario * 1.07; 

        // Saída de dados

        System.out.printf("O salário do funcionário com o aumento de 7%% é: R$ %.2f", resp);
    }
}
