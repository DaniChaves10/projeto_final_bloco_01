package pet_shop.model;

public class Produto  extends ItemCatalogo{

	private String marca;
	public Produto(int id, String nome, float preco, int tipo, String marca) {
		super(id, nome, preco, tipo);
		this.marca = marca;		
	}
	
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	
	@Override
	public void visualizar() {
		super.visualizar();
		System.out.printf("Nome da Marca: %s%n", this.marca);
	}
}
