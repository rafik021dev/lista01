package Exercicios;
import java.util.Scanner;

public class Exercicio09 {
	public static void main (String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite uma temperatura em Fahrenheit");
		int F = scanner.nextInt();
		float C = (5*(F-32)/9);
		System.out.println(C);
		
		scanner.close();
	}
}