import java.util.Scanner;

import entity.Product;
import exception.ProductNotFoundException;
import service.ProductServiceImpl;

public class ProductInventorySystem {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ProductServiceImpl service=new ProductServiceImpl();
		
		int choice=0;
		do {
			System.out.println("1.Show All Products 2.Search 3.Add Product 5.Exit");
			choice=sc.nextInt();
			
			switch(choice) {
			case 1:
				for(Product pro:service.getAllProducts()) {
					System.out.println(pro);
				}break;
			case 2:
				System.out.println("Type Product Id");
				int proId=sc.nextInt();
				try {
					service.searchProduct(proId);
				} catch (ProductNotFoundException e) {
					System.out.println(e);
				}
				break;
			case 3:
				System.out.println("Enter ProductId");
				int id=sc.nextInt();
				
				System.out.println("Enter Productname");
				String name=sc.next();
				
				System.out.println("Enter Category");
				String category=sc.next();
				
				System.out.println("Enter Price");
				float price=sc.nextInt();
				
				System.out.println("Enter quantity");
				int stock=sc.nextInt();
				
				service.addNewProduct(new Product(id, name, category, price, stock));
				break;
			case 5:
				System.out.println("Exiting...");
				break;
				
			default:
				System.out.println("Invalid");
				
			}
		}while(choice!=5);
	
	}

}
