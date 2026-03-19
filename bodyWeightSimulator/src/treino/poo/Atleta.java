package treino.poo;

public class Atleta extends Pessoa {

	public Atleta(String nome, double peso) {
		super(nome, peso);
	}
	
	@Override
	void comer(Comida comida) {
		super.comer(comida);
		this.setPeso(getPeso() - 0.1); // Atleta "queima" um pouco.
	}
	
	@Override
	boolean correr(double km) {
		boolean conseguiu = super.correr(km);
		if(conseguiu) {
			this.setPeso(getPeso() - 0.1); // Atleta "queima" mais.	
		}
		return conseguiu;
	}
	
}
