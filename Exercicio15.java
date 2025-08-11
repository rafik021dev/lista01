package Exercicios;
import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o tamanho da área a ser pintada em m2");
        double dArea = scanner.nextDouble();

        double dLitrosNecessarios = dArea / 3.0;
        double dLatasNecessarias = Math.ceil(dLitrosNecessarios / 18.0);
        double dPrecoTotal = dLatasNecessarias * 80.0;

        System.out.println("Quantidade de latas de tinta: " + dLatasNecessarias);
        System.out.println("Preço total: R$ " + dPrecoTotal);

        scanner.close();
    }
}

