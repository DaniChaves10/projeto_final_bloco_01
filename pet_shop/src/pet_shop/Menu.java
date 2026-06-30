package pet_shop;

import java.util.InputMismatchException;
import java.util.Scanner;

import pet_shop.controller.ItemController;
import pet_shop.model.ItemCatalogo;
import pet_shop.model.Produto;
import pet_shop.model.Servico;

public class Menu {

	private static final Scanner leia = new Scanner(System.in);
	private static final ItemController itemController = new ItemController();

	public static void main(String[] args) {
		int opcao;

		criarItensTeste();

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
				case 1 -> {
					System.out.println("Cadastrar Item\n\n");
					cadastrarItem();
					keyPress();
				}
				case 2 -> {
					System.out.println("Listar todos os Itens\n\n");
					listarItens();
					keyPress();
				}
				case 3 -> {
					System.out.println("Consultar dados do Item - por ID\n\n");
					procurarItemPorId();
					keyPress();
				}
				case 4 -> {
					System.out.println("Atualizar dados do Item\n\n");
					atualizarItem();
					keyPress();
				}
				case 5 -> {
					System.out.println("Apagar o Item\n\n");
					deletarItem();
					keyPress();
				}
				default -> {
					System.out.println("\nOpção Inválida!\n");
					keyPress();
				}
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

	private static void criarItensTeste() {
		itemController.cadastrar(new Produto(itemController.gerarId(), "Ração Cães 10kg", 149.90f, 1, "NutriPet"));
		itemController.cadastrar(new Servico(itemController.gerarId(), "Banho e Tosa", 80.00f, 2, 60));
	}

	private static void listarItens() {
		itemController.listarTodos();
	}

	private static void cadastrarItem() {
		System.out.print("Digite o nome do item: ");
		String nome = leia.nextLine();

		System.out.print("Digite o Tipo do item (1 - Produto | 2 - Serviço): ");
		int tipo = leia.nextInt();

		System.out.print("Digite o Preço do item: ");
		float preco = leia.nextFloat();
		leia.nextLine();

		switch (tipo) {
			case 1 -> {
				System.out.print("Digite a marca do produto: ");
				String marca = leia.nextLine();
				itemController.cadastrar(new Produto(itemController.gerarId(), nome, preco, tipo, marca));
			}
			case 2 -> {
				System.out.print("Digite a duração estimada (em minutos): ");
				int duracao = leia.nextInt();
				leia.nextLine();
				itemController.cadastrar(new Servico(itemController.gerarId(), nome, preco, tipo, duracao));
			}
			default -> System.out.println("Tipo de item inválido!");
		}
	}

	private static void procurarItemPorId() {
		System.out.print("Digite o ID do item: ");
		int id = leia.nextInt();
		leia.nextLine();

		itemController.procurarPorId(id);
	}

	private static void deletarItem() {
		System.out.print("Digite o ID do item: ");
		int id = leia.nextInt();
		leia.nextLine();

		ItemCatalogo item = itemController.buscarNaCollection(id);

		if (item != null) {
			System.out.print("\nTem certeza que deseja excluir o item? (S/N): ");
			String confirmacao = leia.nextLine();

			if (confirmacao.equalsIgnoreCase("S")) {
				itemController.deletar(id);
			} else {
				System.out.println("\nOperação cancelada!");
			}
		} else {
			System.out.printf("\nO item ID %d não foi encontrado!%n", id);
		}
	}

	private static void atualizarItem() {
		System.out.print("Digite o ID do item: ");
		int id = leia.nextInt();
		leia.nextLine();

		ItemCatalogo item = itemController.buscarNaCollection(id);

		if (item != null) {
			String nome = item.getNome();
			int tipo = item.getTipo();
			float preco = item.getPreco();

			System.out.printf("Nome atual: %s\nDigite o novo nome (ENTER para manter): ", nome);
			String entrada = leia.nextLine();
			nome = entrada.isEmpty() ? nome : entrada;

			System.out.printf("Preço atual: %.2f\nDigite o novo preço (ENTER para manter): ", preco);
			entrada = leia.nextLine();
			preco = entrada.isEmpty() ? preco : Float.parseFloat(entrada.replace(",", "."));

			switch (tipo) {
				case 1 -> {
					String marca = ((Produto) item).getMarca();
					System.out.printf("Marca atual: %s\nDigite a nova marca (ENTER para manter): ", marca);
					entrada = leia.nextLine();
					marca = entrada.isEmpty() ? marca : entrada;
					itemController.atualizar(new Produto(id, nome, preco, tipo, marca));
				}
				case 2 -> {
					int duracao = ((Servico) item).getDuracaoMinutos();
					System.out.printf("Duração atual: %d min\nDigite a nova duração (ENTER para manter): ", duracao);
					entrada = leia.nextLine();
					duracao = entrada.isEmpty() ? duracao : Integer.parseInt(entrada);
					itemController.atualizar(new Servico(id, nome, preco, tipo, duracao));
				}
				default -> System.out.println("Tipo de item inválido!");
			}
		} else {
			System.out.printf("\nO item número %d não foi encontrado!%n", id);
		}
	}
}