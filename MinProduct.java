package collections.com;

import java.util.Collections;
import java.util.HashSet;
import java.util.ArrayList;

public class MinProduct {

	public static void main(String[] args) {
		HashSet<Product> hs=new HashSet<Product>();
		hs.add(new Product(103, "Wireless Mouse", "Electronics", 1200));
		hs.add(new Product(101, "Mechanical Keyboard", "Electronics", 3500));
		hs.add(new Product(105, "Running Shoes", "Footwear", 2500));
		hs.add(new Product(102, "Coffee Mug", "Kitchen", 500));
		hs.add(new Product(104, "Laptop Backpack", "Accessories", 1200));
		hs.add(new Product(101, "Gaming Keyboard", "Electronics", 4500));
		System.out.println(hs);
		System.out.println("unique size of hashset is"+hs.size());
		ArrayList<Product> al= new ArrayList<Product>(hs);
		Collections.sort(al, (a, b) -> {
			if(a.price==b.price) {
				return a.productname.compareTo(b.productname);
			}
			return a.price-b.price;
		});
		System.out.println(al);
	}

}
