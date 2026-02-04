package exercicio1;

public class Livro {
	String nome;
	String autor;
	String genero;
	int qtdPaginas;
	
	
	public Livro(String nome, String autor, String genero, int qtdPaginas) {
		
		this.nome = nome;
		this.autor = autor;
		this.genero = genero;
		this.qtdPaginas = qtdPaginas;
		
				
		
	}
	
	public void mostrarLivro(int indice) {
		
		System.out.println(indice + " - " + nome + 
				" | Autor:" + autor +
				" | Genero:"+ genero +
				" | Quantidade de Páginas:"+qtdPaginas);
				
		
	}

}
