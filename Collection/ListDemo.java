package Collection;
import java.util.*;
public class ListDemo {
	public static void main(String[] args) {
		List<Integer> list = new ArrayList<>();
		list.add(3);
		list.add(10);
		System.out.println(list);
		int sum=0;
		for(int num : list) {
			sum = sum+num;
		}
		System.out.println(sum);
		System.out.println(list.get(1));
		try {
			System.out.println(list.get(2));
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		list.set(1, null);
		System.out.println(list);
		System.out.println(list.isEmpty());
		System.out.println(list.contains(null));
		List<Integer> list2 = new ArrayList<>();
		list2.addAll(list);
		System.out.println(list2);
	}
}
