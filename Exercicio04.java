package Exercicios;
import java.util.Scanner;

public class Exercicio04 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite 4 notas bimestrais");
		
		float fNota1 = scanner.nextFloat();
		float fNota2 = scanner.nextFloat();
		float fNota3 = scanner.nextFloat();
		float fNota4 = scanner.nextFloat();
		float fMedia = (fNota1 + fNota2 + fNota3 + fNota4) / 4;
		
		System.out.println("A média do aluno é: " + fMedia);
	
		scanner.close();
		
	}
}
