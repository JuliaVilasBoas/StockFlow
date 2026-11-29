package primeiro1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		ArrayList<Product> list = new ArrayList<>();

		int id;
		String name;
		double price;
		int quantity;

		int a;

		do {

			System.out.println(" STOCKFLOW ");
			System.out.println(" ");
			System.out.println(" 1 - Cadastrar produto ");
			System.out.println(" 2 - Listar produtos ");
			System.out.println(" 3 - Pesquisar produto ");
			System.out.println(" 4 - Adicionar estoque ");
			System.out.println(" 5 - Retirar estoque ");
			System.out.println(" 6 - Consultar estoque baixo ");
			System.out.println(" 0 - Sair ");

			System.out.print("Escolha uma opção: ");

			a = sc.nextInt();
			int ide;
			boolean o = false;
			int y;

			switch (a) {

			case 1:
				System.out.println("Cadastrar produto");
				id = sc.nextInt();
				sc.nextLine();
				name = sc.nextLine();
				price = sc.nextDouble();
				quantity = sc.nextInt();
				sc.nextLine();

				Product produtin = new Product(id, name, price, quantity);

				System.out.println();
				System.out.println(produtin.getId());
				System.out.println(produtin.getName());
				System.out.println(produtin.getPrice());
				System.out.println(produtin.getQuantity());
				System.out.println();
				System.out.println();

				list.add(produtin);

				break;
			case 2:
				System.out.println("Listar produtos");
				if (list.isEmpty()) {
					System.out.println("Sem produtos cadastrados");
				} else {
					for (Product p : list) {
						System.out.println("ID = " + p.getId());
						System.out.println("Nome = " + p.getName());
						System.out.println("Preço = " + p.getPrice());
						System.out.println("Quantidade = " + p.getQuantity());

						System.out.println("-----------------");
					}
				}

				break;

			case 3:
				System.out.println("Pesquisar produto");
				System.out.println();
				System.out.println("Digite o Id do produto :");
				System.out.println();
				ide = sc.nextInt();
				for (Product p : list) {
					if (ide == p.getId()) {

						System.out.println("ID = " + p.getId());
						System.out.println("Nome = " + p.getName());
						System.out.println("Preço = " + p.getPrice());
						System.out.println("Quantidade = " + p.getQuantity());

						o = true;

					}
				}

				if (o == false) {
					System.out.println("Id não encontrado");
				}

				break;
			case 4:
				System.out.println("Adicionar estoque");
				System.out.println();
				System.out.println("Digite o Id do produto :");
				System.out.println();
				ide = sc.nextInt();
				for (Product p : list) {
					if (ide == p.getId()) {

						System.out.println("Qual a quantidade do produto? ");
						y = sc.nextInt();

						if (p.addStock(y)) {

							System.out.println("Quantidade do produto adicionado ao stock");
						} else {
							System.out.println("Digite quantidade valida");
						}

						o = true;

					}
				}

				if (o == false) {
					System.out.println("Id não encontrado");
				}

				break;
			case 5:
				System.out.println("Retirar estoque");
				System.out.println();
				System.out.println("Digite o Id do produto :");
				System.out.println();
				ide = sc.nextInt();
				for (Product p : list) {
					if (ide == p.getId()) {

						System.out.println("Qual a quantidade do produto? ");
						y = sc.nextInt();

						if (p.removeStock(y)) {

							System.out.println("Quantidade do produto retirado do stock");
						} else {
							System.out.println("Maior que o estoque disponível");
						}

						o = true;

					}
				}

				if (o == false) {
					System.out.println("Id não encontrado");
				}

				break;
			case 6:
				System.out.println("Consultar estoque baixo");
				
				
				
				break;
			case 0:
				System.out.println("Menu encerrado");
				break;
			default:
				System.out.println("Digite opção valida");
				break;

			}

		} while (a != 0);

		sc.close();
	}

}
