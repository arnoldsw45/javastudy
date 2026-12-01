package javaStudy;

interface MyFunction{
	int calc(int x,int y);
}

interface MyFunction2{
	int calc(int x);
}

interface MyFunction3{
	void print();
}

public class LambdaEx {

	public static void main(String[] args) {
		MyFunction add = (x,y)->{return x+y;};
		MyFunction minus = (x,y)->x-y;
		
		System.out.println(add.calc(1, 2));
		System.out.println(minus.calc(1, 2));
		
		MyFunction2 square = x -> x*x;
		System.out.println(square.calc(2));
		
		MyFunction3 f =() -> {
			System.out.println("Hello");
		};
		f.print();
		f=()->System.out.println("안녕");
		f.print();
	}

}
