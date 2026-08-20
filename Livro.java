package Biblioteca;

public class Livro {
	private String titulo;
	private String autor;
	private int qtdDisponivel;
	
	public Livro(String titulo, String autor, int qtdDisponivel) {
		this.titulo = titulo;
		this.autor = autor;
		this.qtdDisponivel = qtdDisponivel;
	}
		
		public String getTitulo() {
			return titulo;
			
		}
		public void setTitulo(String titulo) {
			this.titulo = titulo;
		}
		public void exibirInfo() {
			System.out.println("titulo:" + titulo);
			System.out.println("autor:" + autor);
			System.out.println("quantidade disponivel:" + qtdDisponivel);
			
		}
		public void emprestar() {
			if(qtdDisponivel>0) {
				qtdDisponivel--;
			}
			
		}
	}