package anime_store.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="products")
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	private double price;
	private String category;
	private String image;
	public Product()
	{
		
	}
	public Product(Integer id, String name, double price, String category, String image)
	{
		this.id=id;
		this.name=name;
		this.price=price;
		this.category=category;
		this.image=image;
	}
	public Integer getId()
	{
		return id;
	}
	public void setId(Integer id)
	{
		this.id=id;
	}
	public String getName()
	{
		return name;
		
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public double getPrice()
	{
		return price;
	}
	public void setPrice(double price)
	{
		this.price=price;
	}
	public String getCategory()
	{
		return category;
	}
	public void setCategory(String category)
	{
		this.category= category;
	}
	public String getImage()
	{
		return image;
	}
	public void setImage(String image)
	{
		this.image=image;
	}

}
