package Exercicios;
import java.util.Scanner;

public class Exercicio06 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite o raio do círculo");
		float fRaio = scanner.nextFloat();
		double dArea = Math.PI * Math.pow(fRaio, 2);
		
		System.out.println("A área do círculo é: " + dArea);
		
		scanner.close();
	}
}
