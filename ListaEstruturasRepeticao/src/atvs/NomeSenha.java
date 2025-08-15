package atvs;
import java.util.Scanner;

public class NomeSenha {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		String nome = "";
		String senha = "";
		
		do{
			System.out.print("Insira o nome de usuário: ");
			nome = in.nextLine();
			System.out.print("Insira a senha do usuário: ");
			senha = in.nextLine();
			
			if (nome.equals(senha)) {
				System.out.println("Informações invalidas");
			}
		} while (nome.equals(senha));
		System.out.println("Informações validas");
		
		in.close();
	}

}