package Exercicios;
import java.util.Scanner;

public class Exercicio08 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite o quanto ganha por hora");
		float fSalHora = scanner.nextFloat();
		System.out.println("Digite o numero de horas trabalhadas no mes");
		int iHorasMes = scanner.nextInt();
		System.out.println("Seu salario do mes é R$: " + fSalHora*iHorasMes);
		
		scanner.close();
	}
}
