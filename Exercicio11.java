package Exercicios;
import java.util.Scanner;

public class Exercicio11 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite sua altura em metros");
		float fAltura = scanner.nextFloat();
		System.out.println("Seu peso ideal: " + (72.7*fAltura - 58));
		
		scanner.close();
	}
}