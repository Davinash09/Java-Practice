package Exception;
import java.util.Scanner;
class InvalidProductException extends Exception{
	public InvalidProductException(String msg) {
		super(msg);
	}
}
class InsufficientStockException extends Exception{
	public InsufficientStockException(String msg) {
		super(msg);
	}
}
class ProductNotFoundException extends Exception{
	public ProductNotFoundException(String msg) {
		super(msg);
	}
}
class product{
	int productid;
	String productName;
	int price;
	int quantity;
	product(int productid,String productName,int price,int quantity){
		this.productid=productid;
		this.productName=productName;
		this.price=price;
		this.quantity=quantity;
	}
}
class Inventory extends product{

	Inventory(int productid, String productName, int price, int quantity,int Product[]) {
		super(productid, productName, price, quantity);
		// TODO Auto-generated constructor stub
		
	}
	
}
public class ProductInventoryManagement {

}
