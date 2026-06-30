package pet_shop.model;

public class Servico extends  ItemCatalogo{
	
	private int duracaoMinutos;
	
	public Servico(int id, String nome, float preco, int tipo, int duracaoMinutos) {
		super(id, nome, preco, tipo);
		this.duracaoMinutos = duracaoMinutos;		
	}

	public int getDuracaoMinutos() {
		return duracaoMinutos;
	}



	public void setDuracaoMinutos(int duracaoMinutos) {
		this.duracaoMinutos = duracaoMinutos;
	}



	@Override
	public void visualizar() {
		super.visualizar();
		System.out.printf("Duração Estimada: %s%n", this.duracaoMinutos);
	}

}
