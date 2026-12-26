package collections.com;

import java.util.Objects;

public class Product implements Comparable<Product>{
	int productid;
	String productname;
	String category;
	int price;
	public Product(int productid, String productname, String category, int price) {
		super();
		this.productid = productid;
		this.productname = productname;
		this.category = category;
		this.price = price;
	}
	public int getProductid() {
		return productid;
	}
	public void setProductid(int productid) {
		this.productid = productid;
	}
	public String getProductname() {
		return productname;
	}
	public void setProductname(String productname) {
		this.productname = productname;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	
	public boolean equals(Object obj) {
		if(this==obj) {
			return true;
		}
		if(this.getClass()!=obj.getClass()) {
			return false;
		}
		Product p1= (Product) obj;
		return this.productid==p1.productid;
	}
	public int compareTo(Product other) {
		return Integer.compare(this.productid,other.productid);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(productid);
	}
	@Override
	public String toString() {
		return "Product [productid=" + productid + ", productname=" + productname + ", category=" + category
				+ ", price=" + price + "]";
	}
}
