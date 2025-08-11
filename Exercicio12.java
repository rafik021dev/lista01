package Exercicios;
import java.util.Scanner;

public class Exercicio12{

  public static void main(String[] args) {

  Scanner scanner = new Scanner(System.in);
  
	  System.out.println("Digite sua altura em metros");
   float fAltura = scanner.nextFloat();
   double dAltHom = (72.7*fAltura) - 58;
   double dAltFem = (62.1*fAltura) - 44.7;
   System.out.println("Altura ideal: ");
   System.out.println("Homem: " + dAltHom);
   System.out.println("Mulher: " + dAltFem);
   
   scanner.close();	
	}
}
