package pet_shop.repository;

import pet_shop.model.ItemCatalogo;
	
public interface ItemRepository {
		
		// CRUD
	    public void procurarPorId(int id);
	    public void listarTodos();
	    public void cadastrar(ItemCatalogo item);
	    public void atualizar(ItemCatalogo item);
	    public void deletar(int id);
	    
	}
