package javaStudy;

interface MyFunction_LambdaEx5<T>{
	void print(T x);
}

public class LambdaEx5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MyFunction_LambdaEx5<String> f1 = x->
		System.out.println(x.toString());
		f1.print("ABC");
		
		MyFunction_LambdaEx5<Integer> f2 = x ->
		System.out.println(x.toString());
		f2.print(100);
	}

}
