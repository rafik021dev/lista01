package Exercicios;
import java.util.Scanner;

public class Exercicio05 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite uma medida em metros");
		float fCent = scanner.nextFloat();
		System.out.println(fCent + "m equivale a " + fCent*100 + " Centímetros");
		
		scanner.close();
	}

}
