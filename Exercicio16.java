package Exercicios;
import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o tamanho da área a ser pintada em m2");
        double dArea = scanner.nextDouble();

        double dLitrosNecessarios = dArea / 6.0;

        double dLatas18 = Math.ceil(dLitrosNecessarios / 18.0);
        double dPrecoLatas18 = dLatas18 * 80.0;

        double dGaloes36 = Math.ceil(dLitrosNecessarios / 3.6);
        double dPrecoGaloes36 = dGaloes36 * 25.0;

        System.out.println("Situação 1: Apenas latas de 18 litros");
        System.out.println("Quantidade: " + dLatas18);
        System.out.println("Preço total: R$ " + dPrecoLatas18);

        System.out.println("Situação 2: Apenas galões de 3,6 litros");
        System.out.println("Quantidade: " + dGaloes36);
        System.out.println("Preço total: R$ " + dPrecoGaloes36);

        scanner.close();
    }
}
