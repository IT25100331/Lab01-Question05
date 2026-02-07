public class Calculator {
	public static int add(int a, int b) {
		return a + b;
	}
		
	public static int multiply(int a, int b) {
		return a * b;
	}

	public static int square(int a) {
		return a * a;
	}

public static void main (String [] args) {
	
// expression: (3 ∗ 4 + 5 ∗ 7)^2
	int sum1 = square (add (multiply(3, 4), multiply(5, 7)));
	System.out.println("Result of expression 1 = "+ sum1);
	
// expression: (4 + 7)^2 + (8 + 3)^2
	int num1 = square (add(4, 7));
	int num2 = square (add(8, 3));
	int sum2 = add(num1, num2);
	System.out.println("Result of expression 2 = "+ sum2);
}
}
	