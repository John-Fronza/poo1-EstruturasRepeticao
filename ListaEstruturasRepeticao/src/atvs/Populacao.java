package atvs;
import java.util.Scanner;

public class Populacao {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int anos = 0;
		double populacaoA = 0;
		double populacaoB = 0;
		double crescimentoA = 0;
		double crescimentoB = 0;
		
		System.out.print("Insira um valor para a população A: ");
		populacaoA = in.nextDouble();
		System.out.print("Insira um valor para a população B: ");
		populacaoB = in.nextDouble();
		System.out.print("Insira um valor de crescimento para a população A: ");
		crescimentoA = in.nextDouble();
		System.out.print("Insira um valor de crescimento para a população B: ");
		crescimentoB = in.nextDouble();
	
		// popA + (creA*popA)
		
		in.close();
	}

}