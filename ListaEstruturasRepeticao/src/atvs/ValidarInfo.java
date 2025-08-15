package atvs;
import java.util.Scanner;

public class ValidarInfo {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		String nome = "";
		int idade = 0;
		int salario = 0;
		String sexo = "";
		String estado = "";
		boolean infovalida = false;
		
		do{
			infovalida = true;
			
			System.out.print("Insira o nome de usuário: ");
			nome = in.nextLine();
			if (nome.length() < 3) {
				System.out.println("Nome precisa ter mais de 3 caracteres.");
				infovalida = false;
			}
			
			System.out.print("Insira a sua idade: ");
			idade = in.nextInt();
			if (idade < 0 || idade > 150) {
				System.out.println("Idade deve ser entre 0 e 150.");
				infovalida = false;
			}
			
			System.out.print("Insira o seu salário: ");
			salario = in.nextInt();
			if (salario <= 0) {
				System.out.println("Salário tem que ser maior que 0.");
				infovalida = false;
			}
			
			in.nextLine();
			
			System.out.print("Insira o seu sexo: ");
			sexo = in.nextLine();
			if (!sexo.equalsIgnoreCase("M") && !sexo.equalsIgnoreCase("F")) {
				System.out.println("Sexo precisa ser 'F' ou 'M'.");
				infovalida = false;
			}
			
			System.out.print("Insira o seu estado civil: ");
			estado = in.nextLine();
			if (!estado.equalsIgnoreCase("S") && !estado.equalsIgnoreCase("C") && !estado.equalsIgnoreCase("V") && !estado.equalsIgnoreCase("D")) {
				System.out.println("Estado civil precisa ser 'S', 'C', 'V' ou 'D'.");
				infovalida = false;
			}
			
		} while (!infovalida);
		System.out.println("Informações validas");
		
		in.close();
	}

}