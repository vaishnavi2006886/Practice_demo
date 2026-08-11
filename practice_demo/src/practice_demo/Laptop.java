package practice_demo;
import java.util.ArrayList;

public class Laptop {

	public static void main(String[] args) {
		ArrayList<Laptop1> l=new ArrayList();
		Laptop1 l1=new Laptop1(1.1,"Dell",18);
		Laptop1 l2=new Laptop1(2.0,"HP",32);
		Laptop1 l3=new Laptop1(3.0,"Lenovo",68);
		l.add(l1);
		l.add(l2);
		l.add(l3);
		for(Laptop1 o:l) {
			o.display();		}
		

	}

}
