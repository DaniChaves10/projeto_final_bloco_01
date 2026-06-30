package pet_shop;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {

	private static final Scanner leia = new Scanner(System.in);

	public static void main(String[] args) {
		int opcao;

		while (true) {
			System.out.println("*****************************************************");
			System.out.println("                PETSTYLE LOJA VIRTUAL                ");
			System.out.println("*****************************************************");
			System.out.println("            1 - Cadastrar Item                       ");
			System.out.println("            2 - Listar todos os Itens                ");
			System.out.println("            3 - Buscar Item por ID                   ");
			System.out.println("            4 - Atualizar Dados do Item              ");
			System.out.println("            5 - Apagar Item                          ");
			System.out.println("            0 - Sair                                 ");
			System.out.println("*****************************************************");
			System.out.print("Entre com a opção desejada: ");

			try {
				opcao = leia.nextInt();
				leia.nextLine();
			} catch (InputMismatchException e) {
				opcao = -1;
				System.out.println("\nDigite um número inteiro entre 0 e 5!");
				leia.nextLine();
			}

			if (opcao == 0) {
				System.out.println("\nPetStyle - Seu pet sempre na moda e bem cuidado!");
				sobre();
				leia.close();
				System.exit(0);
			}

			switch (opcao) {
			case 1 -> { System.out.println("Cadastrar Item\n\n"); keyPress(); }
			case 2 -> { System.out.println("Listar todos os Itens\n\n"); keyPress(); }
			case 3 -> { System.out.println("Consultar dados do Item - por ID\n\n"); keyPress(); }
			case 4 -> { System.out.println("Atualizar dados do Item\n\n"); keyPress(); }
			case 5 -> { System.out.println("Apagar o Item\n\n"); keyPress(); }
			default -> { System.out.println("\nOpção Inválida!\n"); keyPress(); }
			}
		}
	}

	public static void sobre() {
		System.out.println("\n*********************************************************");
		System.out.println("Projeto Desenvolvido por: Daniel Araujo Chaves           ");
		System.out.println("GitHub: github.com/DaniChaves10                          ");
		System.out.println("*********************************************************");
	}

	public static void keyPress() {
		System.out.println("\nPressione Enter para continuar...");
		leia.nextLine();
	}
}