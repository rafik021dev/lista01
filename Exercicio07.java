package Exercicios;
import java.util.Scanner;

public class Exercicio07 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite um numero");
		float fNum1 = scanner.nextFloat();
		
		System.out.println(fNum1 + " ao quadrado = " + Math.pow(fNum1, 2));

		scanner.close();
	}
}
