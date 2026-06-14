package anime_store.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import anime_store.entity.Product;
public interface ProductRepository 
	extends JpaRepository<Product, Integer>{
		
	List <Product> findByCategory(String category);
	List<Product> findByNameContaining(String name);

}
