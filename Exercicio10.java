package Exercicios;
import java.util.Scanner;

public class Exercicio10 {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Digite 2 numeros inteiros e 1 real");
		int iNum1 = scanner.nextInt();
		int iNum2 = scanner.nextInt();
		float iNum3 = scanner.nextFloat();
		
		System.out.println("Produto do dobro do primeiro com metade do segundo: " + (2*iNum1)*iNum2/2);
		System.out.println("Soma do triplo do primeiro com o terceiro: " + 3*iNum1 + iNum3);
		System.out.println("Terceiro elevado ao cubo.: " + Math.pow(iNum3, 3));
		
		scanner.close();
	}
}
