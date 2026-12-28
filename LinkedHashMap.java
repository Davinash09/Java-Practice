package Collection;

import java.util.*;

public class LinkedHashMapDemo {
	
	public static void main(String[] args) {
		HashMap<Integer,String> hm = new HashMap<>();
		
		hm.put(101,"sam");
		hm.put(102, "ram");
		hm.put(103, "Davi");
		hm.put(103, "davx");
		hm.put(104, "ravii");
		System.out.println(hm);
		
		Set<Integer> keys = hm.keySet();
		System.out.println(keys);
		Collection<String> values = hm.values();
		System.out.println(values);
		
		System.out.println(hm.get(101));
		
		for(Integer key:keys) {
			if(key%2==0) {
				System.out.println(key+":"+hm.get(key));
			}
		}
		for(String s:values) {
			if(s.charAt(0)=='r') {
				System.out.println(s);
			}
		}
		
	}

}
