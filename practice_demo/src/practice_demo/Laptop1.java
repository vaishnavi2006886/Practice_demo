package practice_demo;

public class Laptop1 {
	double version;
	String name;
	int RAM;
	public Laptop1(double version, String name, int Ram) {
		this.version=version;
		this.name=name;
		this.RAM=RAM;
	}
	public void display() {
		System.out.println("Version:"+version+ "Name:"+name+ "RAM:"+RAM);
	}

}
