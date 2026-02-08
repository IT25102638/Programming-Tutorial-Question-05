public class Calculator {
	
	public static int add(int a,int b) {
		return a + b;
	}
	public static int multiply(int a,int b ) {
		return a * b;
	}
	public static int square(int a) {
		return a * a;
	}
	public static void main(String[]args) {
		int exp_1 = square(add(multiply(3,4),multiply(5,7))); //expression 1
		
		int exp_2 = add(square(add(4,7)),square(add(8,3))); //expression 2
		
		System.out.println("Result of (3 * 4 + 5 * 7)^2      : "+exp_1);
		System.out.println("Result of (4 + 7)^2 + (8 + 3)^2  : "+exp_2);
	}
}