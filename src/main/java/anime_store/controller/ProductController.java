package anime_store.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

import anime_store.entity.Product;
import anime_store.service.ProductService;

@CrossOrigin(origins = "*")
@RestController
public class ProductController {

	@Autowired
	private ProductService productService;
   

    @GetMapping("/products")
    public List<Product> getProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable int id) {
        return productService.getProductById(id);
    }

    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }

    @PutMapping("/products/{id}")
    public Product updateProduct(@PathVariable int id,
                                 @RequestBody Product product) {

        Product existing = productService.getProductById(id);

        if (existing != null) {
            existing.setName(product.getName());
            existing.setPrice(product.getPrice());
            existing.setCategory(product.getCategory());
            existing.setImage(product.getImage());

            return productService.saveProduct(existing);
        }

        return null;
    }
    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable int id)
    {
    	productService.deleteProduct(id);
    	return "Product Deleted Successfully";
    }
    @GetMapping("/products/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category)
    {
    	return productService.getProductsByCategory(category);
    }
    @GetMapping("/products/search/{name}")
    public List<Product> searchProducts(@PathVariable String name)
    {
    	return productService.searchProducts(name);
    }
    
    }


