package Comparator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
public class CustomEmployeeIds {
	public static void main(String[] args) {
		ArrayList<Employee> a1= new ArrayList();
		a1.add(new Employee(1,"Davi"));
		a1.add(new Employee(2,"Davv"));
		a1.add(new Employee(3,"Davx"));
		System.out.println(a1);
		Comparator<Employee> cemp = (e1,e2)->(e1.empid<e2.empid)?1:(e1.empid<e2.empid)?-1:0;
		Collections.sort(a1,cemp);
		System.out.println(a1);
	}
}
