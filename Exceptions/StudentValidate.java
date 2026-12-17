package Exception;
import java.util.Scanner;

class InvalidMarksException extends Exception {
	public InvalidMarksException(String msg) {
		super(msg);
	}
}
class FailException extends Exception{
	public FailException(String msg) {
		super(msg);
	}
}

class Student {
	int studentId;
	String studentName;
	int marks[];
	Student(int studentId,String studentName,int marks[]){
		this.studentId=studentId;
		this.studentName=studentName;
		this.marks=marks;
	}
	void validateMarks() throws InvalidMarksException{
		for(int i=0 ; i<marks.length ; i++) {
			if(marks[i]<0 || marks[i]>100) {
				throw new InvalidMarksException("Invalis marks !! Marks must be between 0 and 100");
			}
		}
	}
	int totalmarks() {
		int total = 0;
		for(int i=0 ; i<marks.length ; i++) {
			total+=marks[i];
		}
		return total;
	}
	double calculatepercentage() {
		int pre = totalmarks()/marks.length;
		return pre;
		
	}
	void checkresult() throws FailException{
		for(int i=0 ; i<marks.length ; i++) {
			if(marks[i]<35) {
				throw new FailException("Student failed !! Minimum 35 marks required in a subject");
			}
			else {
				System.out.println("Result : Pass");
			}
		}
	}
	void display() {
		System.out.println("=======Student Details=======");
		System.out.println("Student ID:"+studentId);
		System.out.println("Student Name:"+studentName);
		for(int i=0 ; i<marks.length ; i++) {
			System.out.println("Subject"+(i+1)+":"+marks[i]);
		}
		System.out.println("Total Marks:"+totalmarks());
		System.out.println("Percentage:"+calculatepercentage());
	}
	
}
public class StudentValidate{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter student Id: ");
		int id = sc.nextInt();
		System.out.print("Enter Student Name: ");
		String name = sc.next();
		System.out.print("Enter no.of subjects");
		int n = sc.nextInt();
		int[] arr = new int[n];
		System.out.print("Enter marks: ");
		for(int i=0 ; i<n ; i++) {
			System.out.println("Enter marks for subject: "+(i+1));
			arr[i] = sc.nextInt();
		}
		Student s = new Student(id,name,arr);
		try {
			s.validateMarks();
			s.display();
			s.checkresult();
		}
		catch(InvalidMarksException e) {
			System.out.println(e.getMessage());
		}
		catch(FailException e) {
			System.out.println(e.getMessage());
		}
		
	}
}
