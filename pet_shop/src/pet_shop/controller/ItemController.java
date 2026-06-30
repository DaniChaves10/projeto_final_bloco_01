package pet_shop.controller;

import java.util.ArrayList;
import java.util.List;

import pet_shop.model.ItemCatalogo;
import pet_shop.repository.ItemRepository;

public class ItemController  implements ItemRepository{

	private List<ItemCatalogo> listaItemCatalogos = new ArrayList<ItemCatalogo>();
	int id = 0;

	@Override
	public void listarTodos() {
		for(var item : listaItemCatalogos) {
			item.visualizar();
		}
		
	}

	@Override
	public void cadastrar(ItemCatalogo item) {
		listaItemCatalogos.add(item);
		System.out.println("\nItem cadastrado com sucesso!");
	}

	@Override
	public void atualizar(ItemCatalogo item) {
		
		var buscarItemCatalogo = buscarNaCollection(item.getId());
		
		if(buscarItemCatalogo != null) {
			listaItemCatalogos.set(listaItemCatalogos.indexOf(buscarItemCatalogo), item);
			System.out.printf("\nO item id: %d foi atualizado com sucesso!%n", item.getId());
		}else {
			System.out.printf("\nO item id: %d não foi encontradoa!%n", item.getId());
		}
		
	}

	@Override
	public void procurarPorId(int id) {
		
		var item = buscarNaCollection(id);
		
		if(item != null) {
			item.visualizar();
		}else {
			System.out.printf("\nO item id: %d não foi encontrado!%n", id);
		}
		
	}

	@Override
	public void deletar(int id) {
		
		var item = buscarNaCollection(id);
		
		if(item != null) {
			if(listaItemCatalogos.remove(item) == true) {
				System.out.printf("\nO item id %d foi deletado com sucesso!%n", id);
			}
		}else {
			System.out.printf("\nO item id: %d não foi encontrado!%n", id);
		}
		
	}

	
	// Métodos Auxiliares
	
	public int gerarId() {
		return ++ id;
	}
	
	public ItemCatalogo buscarNaCollection(int id) {
		for(var item : listaItemCatalogos) {
			if(item.getId() == id) {
				return item;
			}
		}
		
		return null;
	}

	
}
