package pet_shop.model;

public abstract class ItemCatalogo {
	
	private int id;
	private String nome;
	private float preco;
	private int tipo;
	
	public ItemCatalogo(int id, String nome, float preco, int tipo) {
		super();
		this.id = id;
		this.nome = nome;
		this.preco = preco;
		this.tipo = tipo;
	}
	
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public float getPreco() {
		return preco;
	}


	public void setPreco(float preco) {
		this.preco = preco;
	}


	public int getTipo() {
		return tipo;
	}


	public void setTipo(int tipo) {
		this.tipo = tipo;
	}
	
	public void visualizar() {
		String strTipo = "";
		switch(this.tipo) {
			case 1 -> strTipo = "Produto";
			case 2 -> strTipo = "Serviço";
		}
		
		
		System.out.println("\n*****************************************************");
		System.out.println("\n                     DADOS DO PRODUTO                ");
		System.out.println("\n*****************************************************");
        System.out.println("Dados do Item:");
        System.out.println("ID: " + this.id);
        System.out.println("Nome: " + this.nome);
        System.out.printf("Preço: %.2f%n", this.preco);
        System.out.println("Tipo: " + strTipo);
	}

}
