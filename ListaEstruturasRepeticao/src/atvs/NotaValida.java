package atvs;
import java.util.Scanner;

public class NotaValida {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int num = 0;
		
		do{
			System.out.print("Insira um número de 0 a 10: ");
			num = in.nextInt();
			if (num < 0 || num > 10) {
				System.out.println("Número não é valido");
			}
		} while (num < 0 || num > 10);
		System.out.println("Número é valido");
		
		in.close();
	}

}