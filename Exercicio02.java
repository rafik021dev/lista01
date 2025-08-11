package Exercicios;
import java.util.Scanner;

public class Exercicio02 {
	public static void main (String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite um numero");
		int iNum = scanner.nextInt();
		System.out.println("O numero digitado foi: " + iNum);
		
		scanner.close();
	}
}
