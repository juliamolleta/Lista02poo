
package Biblioteca;

public class LivroDigital extends Livro {
	
	private double tamanhoArquivo;
	
	public LivroDigital(String titulo,String autor, int qtdDisponivel, double tamanhoArquivo) {
		super(titulo,autor,qtdDisponivel);
		this.tamanhoArquivo=tamanhoArquivo;
	}
		@Override
		public void exibirInfo() {
			super.exibirInfo();
			System.out.println("Tamanho do arquivo:" + tamanhoArquivo + "MB");
		}
	}
	