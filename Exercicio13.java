package Exercicios;

import java.util.Scanner;

public class Exercicio13 {
	
	public static void main(String[] args) {

	Scanner scanner = new Scanner(System.in);
	
	System.out.println("Digite o peso total de peixes: ");
	float fPesoPeixe = scanner.nextFloat();
	
	float fExcesso;
	float fMulta;

	if (fPesoPeixe > 50) {
	    fExcesso = (fPesoPeixe - 50);
	    fMulta = fExcesso * 4;
	} else {
	    fExcesso = 0;
	    fMulta = 0;
	}

	System.out.println("Excesso: " + fExcesso);
	System.out.println("Multa: " + fMulta);
	
	scanner.close();

	}
}
