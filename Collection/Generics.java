package Collection;
import java.util.*;
public class Generics {
	public static void main(String[] args) {
		ArrayList<String> a1 = new ArrayList<>();
		a1.add("Virat");
		a1.add("Kohli");
		a1.add("Bkumar");
		a1.add("Hardik");
		a1.add("TimDavid");
		a1.add("PhilSalt");
		a1.add("Patidar");
		for(String r:a1) {
			System.out.print(r+" ");
		}
		Iterator<String> itr = a1.iterator();
		while(itr.hasNext()) {
			if(itr.next().contains("Kohli")) {
				itr.remove();
			}
		}
		System.out.println();
		for(String str:a1) {
			System.out.print(str+" ");
		}
		ListIterator<String> ltr = a1.listIterator();
		while(ltr.hasNext()) {
			if(ltr.next().contains("Virat")) {
				ltr.set("King");
			}
		}
		System.out.println();
		for(String str:a1) {
			System.out.print(str+" ");
		}
	}
}
