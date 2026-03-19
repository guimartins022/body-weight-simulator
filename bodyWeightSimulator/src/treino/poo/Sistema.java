package treino.poo;

public class Sistema {

	public static void main(String[] args) {
		
		Pessoa atleta = new Atleta("ActiveMan", 85.90);
		System.out.println(atleta); // Chamando o método toString.
		
		Pessoa sedentario = new Sedentario("SedentaMan", 100.20);
		System.out.println(sedentario); // Chamando o método toString novamente.
		
		Comida arroz = new Arroz(0.25);
		Comida feijao = new Feijao(0.15);
		Comida sorvete = new Sorvete(0.3);
		
		atleta.comer(arroz);
		atleta.comer(feijao);
		
		sedentario.comer(arroz);
		sedentario.comer(feijao);
		sedentario.comer(sorvete);
		
		System.out.println(atleta);
		System.out.println(sedentario);
		
		atleta.correr(10.5);
		sedentario.correr(5.5);
		
		System.out.println(atleta);
		System.out.println(sedentario);
		
	}
	
}
