package Exception;
import java.util.Scanner;
class InvalidOrderException extends Exception{
	InvalidOrderException(String msg){
		super(msg);
	}
}

public class OrderManagement {
	static void validateorder(int a , int o) throws InvalidOrderException{
		if(o<a) {
			throw new InvalidOrderException("Out of Stock !! Only "+ a + " Aailable");
		}
		System.out.println("Order placed!!");
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Available Stock : ");
		int a = sc.nextInt();
		System.out.println("Eneter Order : ");
		int o = sc.nextInt();
		
		try {
			validateorder(a,o);
		}catch(InvalidOrderException e) {
			System.out.println(e.getMessage());
		}
	}
}
