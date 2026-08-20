
package Biblioteca;

public class LivroFisico extends Livro {
	
	private String localizacao;
	
	public LivroFisico(String titulo, String autor, int qtdDisponivel, String localizacao) {
		super (titulo,autor,qtdDisponivel);
		this.localizacao=localizacao;
	}
		
		@Override
		public void exibirInfo() {
			super.exibirInfo();
			System.out.println("Localização:" + localizacao);
		
		}
	}
	


