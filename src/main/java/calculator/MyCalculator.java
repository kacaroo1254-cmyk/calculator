package calculator;

public class MyCalculator {
	
	public void calculate(int firstNum, int secondNum, ICalculator calculator) {
		
		int result = calculator.doOperation(firstNum, secondNum);
		System.out.println("result: " + result);
		
	}
	
}
