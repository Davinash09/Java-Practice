package Collection;

import java.util.ArrayList;

public class ArrayLiMeth {

	public static void main(String[] args) {
		ArrayList a1 = new ArrayList();
		a1.add(03);
		a1.add(new Integer(33));
		a1.add(null);
		a1.add("davi");
		a1.add("davx");
		a1.add("davi");
		a1.add('d');
		a1.add(true);
		a1.add(890.89);
		a1.add(53);
		a1.add(1);
		System.out.println(a1);
		System.out.println(a1.contains("davi"));
		System.out.println(a1.get(2));
		System.out.println(a1.isEmpty());
		System.out.println(a1.size());
		System.out.println(a1.remove(2));
		System.out.println(a1.size());
		System.out.println(a1.set(2, "virat"));
		System.out.println(a1);
		ArrayList a2 = new ArrayList();
		a2.add("33");
		a2.add("davi");
		a2.add("davinash");
		a2.add("op");
		a2.add(null);
		//a1.add(a2);
		//System.out.println(a1);
		System.out.println(a2);
		//a1.removeAll(a2);
		//System.out.println(a1);
		a1.retainAll(a2);
		System.out.println(a1);
		ArrayList<Integer> a3 = new ArrayList();
		for(int i=1 ; i<=10 ; i++) {
			a3.add(i);
		}
		System.out.println("List: "+a3);
		ArrayList<Integer> a4 = new ArrayList();
		for(int num:a3) {
			if(num%2==0) {
				a4.add(num);
			}
		}
		System.out.println("Even Numbers: "+a4);
		ArrayList<Integer> a5 = new ArrayList();
		for(int num1:a3) {
			if(num1%2==1) {
				a5.add(num1);
			}
		}
		System.out.println("Odd Numbers: "+a5);
	}

}
