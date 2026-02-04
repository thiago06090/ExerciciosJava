package exercicio1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in); 		
		ArrayList<Livro> estoque = new ArrayList<>();
		
		int opcao = 0;
		
		while(opcao<4) {
			
			System.out.println("=== Cadastro de livoros ===");
			System.out.println("1 - Cadastrar livros");
			System.out.println("2 - Listar livros");
			System.out.println("3 - Remover Livros");
			System.out.println("4 - Sair");
			System.out.println("Escolha: ");
			
			opcao = sc.nextInt();
			sc.nextLine();
			
			if (opcao ==1) {
				
				System.out.println("Nome do livro: ");
				String nome = sc.nextLine();
				
				System.out.println("Autor do Livro: ");
				String autor = sc.nextLine();
				
				System.out.println("Genero do livro: ");
				String genero = sc.nextLine();
				
				System.out.println("Quantidade de Páginas: ");
				int qtdPaginas = sc.nextInt();
				
				estoque.add(new Livro(nome, autor, genero, qtdPaginas));
				System.out.println("Livro adicionado com sucesso!");
				
				
			}
			
			else if (opcao == 2) {
				
				for (int i = 0; i < estoque.size(); i +=1) {
					estoque.get(i).mostrarLivro(i);
				}							
			}
			
			else if (opcao == 3) {
				
				System.out.println("Digite o indice do livro para remove-lo: ");
				int i = sc.nextInt();
				sc.nextLine();
				
				estoque.remove(i);
				System.out.println("Livro Removido com sucesso!");
				
				
			}
			
			
		}
		sc.close();
		System.out.println("Sitema Encerrado!");
		
	}

}
