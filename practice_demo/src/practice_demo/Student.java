package practice_demo;

public class Student {
	int a;
	String b;
	double c;
	public  Student(int a,String b,double c) {
		this.a=a;
		this.b=b;
		this.c=c;
		
	}
	public void display(){
		System.out.println("ID:"+a+"Name:"+b+"Marks:"+c);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student(108,"Vaishnavi",90);
		Student s2=new Student(18,"Sheela",99);
		s1.display();
		s2.display();
		
		
	}

}
