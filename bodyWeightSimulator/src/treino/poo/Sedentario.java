package treino.poo;

public class Sedentario extends Pessoa {

	public Sedentario(String nome, double peso) {
		super(nome, peso);
	}
	
	@Override
	void comer(Comida comida) {
		super.comer(comida);
		this.setPeso(getPeso() - 0.05); // Sedentário "queima" bem pouco.
	}
	
}
