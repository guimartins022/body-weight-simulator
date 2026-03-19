package treino.poo;

public class Pessoa {

	private String nome;
	private double peso;
	
	public Pessoa(String nome, double peso) {
		this.nome = nome;
		this.peso = peso;
	}
	
	// Polimorfismo dinâmico:
	void comer(Comida comida) {
		this.peso += comida.getPeso();
	}
	
	boolean correr(double km) {
		double limiteDeCorrida = 10.5;
		double queima = (this.peso * km) / 7700; // 7700 = 1kg de gordura.
		if(km <= limiteDeCorrida) {
			this.peso -= queima;
			return true;
		} else {
			System.out.println("OVERTRAINING!");
			return false;
		}
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}
	
	@Override
	public String toString() {
		return String.format("Meu nome é %s e eu peso %.2f Kgs",
				this.nome, this.peso);
	}
	
}
