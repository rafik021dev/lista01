package Exercicios;
import java.util.Scanner;

public class Exercicio03 {
	public static void main(String[] args) {
	 
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite dois números");
		int iNum1 = scanner.nextInt();
		int iNum2 = scanner.nextInt();
		int iSoma = iNum1 + iNum2;
		System.out.println("Resultado da soma de " + iNum1 + " + " + iNum2 + " é igual a: " + iSoma);
		
		scanner.close();
	}
}
