
   class Person {
	
	int height = 155;
	int weight = 55;
	void walk() {
		
		System.out.println("person can walk");
		
	}
	void run() {
		System.out.println("person can run");
		
	}
	void sit() {
		System.out.println("person can sit");

	}
	
}
public class Inheritance extends Person {
	void study() {
		System.out.println("student can study");
	}
	public static void main(String[] args) {
		
		Inheritance student=new Inheritance();
		System.out.println("Height is :" +student.height);
		System.out.println("weight is :" +student.weight);
		student.walk();
		student.run();
		student.sit();
		student.study();

	}
}
