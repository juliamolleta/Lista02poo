package SistemaVeiculos;

public class Main {
	public static void main (String [] args) {
		
		Carro carro = new Carro ("Fiat","BMW", 2025,4);
		Moto moto =  new Moto ("Honda","CB 500",2024,500);
		
		carro.exibirInfo();
		System.out.println();
		moto.exibirInfo();
	}

}

