package Java8;

import java.sql.Date;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class PredefinedFuns {
	public static void main(String[] args) {
		Predicate<Integer> p = n->n%2==0;
		System.out.println(p.test(32));
		System.out.println(p.test(10));
		System.out.println(p.test(54));
		
		String[] names = {"Davi","Davx","Abhi","Virat"};
			Predicate<String> p1 = name->name.length()<5;
			for(String str: names) {
				if(p1.test(str)) {
					System.out.println(str);
				}
			}
			//and,or,negate
			Predicate<Integer> p2 = n->n>10;
			Predicate<Integer> p3 = n->n%2==0;
			System.out.println(p2.and(p3).test(420));
			System.out.println(p2.negate().test(2));
			
			//Function:input,output-->Produce result
			Function<Integer,Integer> f1 = val->val*val;
			System.out.println(f1.apply(2));
			System.out.println(f1.apply(10));
			
			//String--->Integer
			Function<String,Integer> f2= st->st.length();
			System.out.println(f2.apply("Davi"));
			System.out.println(f2.apply("Davinash"));
			Function<String,Integer>f3 = r->Integer.parseInt(r);
			System.out.println(f3.apply("890"));
			
			//String--String
			Function<String,String> f4 = sr->sr.toUpperCase();
			System.out.println(f4.apply("davi"));
			
			//Consumer---Not returns anything
			Consumer<String> c1=c->System.out.println(c);
			c1.accept("Virat is great");
			c1.accept("RCB");
			Consumer<String> c2=emp->System.out.println("Name is : "+emp);
			c2.accept("Davi");
			c2.accept("Virat");
			
			//Supplier--->not---->producer --->passing objects
			Supplier<Date> s1 = ()->new Date(0);
	}
}
