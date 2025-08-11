package Exercicios;
import java.util.Scanner;

public class Exercicio14 {
	
	public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite quanto você ganha por hora");
        double dValorHora = scanner.nextDouble();

        System.out.print("Digite o número de horas trabalhadas no mes");
        double dHorasTrabalhadas = scanner.nextDouble();

        double dSalarioBruto = dValorHora * dHorasTrabalhadas;
        double dDescontoIR = dSalarioBruto * 0.11;  
        double dDescontoINSS = dSalarioBruto * 0.08; 
        double dDescontoSindicato = dSalarioBruto * 0.05;
        double dSalarioLiquido = dSalarioBruto - (dDescontoIR + dDescontoINSS + dDescontoSindicato);

        System.out.println("Salário Bruto : R$ " + dSalarioBruto);
        System.out.println("IR : R$ " + dDescontoIR);
        System.out.println("INSS : R$ " + dDescontoINSS);
        System.out.println("Sindicato : R$ " + dDescontoSindicato);
        System.out.println("Salário Líquido : R$ " + dSalarioLiquido);

        scanner.close();
	}
}
