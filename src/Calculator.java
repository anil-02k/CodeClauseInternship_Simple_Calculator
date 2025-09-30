import java.util.Scanner;

public class Calculator {
	private static void printUsage() {
		System.out.println("Usage:");
		System.out.println("  Interactive: run without args and follow prompts");
		System.out.println("  CLI: Calculator <number1> <op> <number2>");
		System.out.println("    <op> one of: + - * /");
	}

	private static double compute(double a, String op, double b) {
			switch (op) {
			case "+":
				return a + b;
			case "-":
				return a - b;
				case "*":
				case "x":
				case "X":
				case "×":
				return a * b;
			case "/":
				if (b == 0) {
					throw new ArithmeticException("Division by zero");
				}
				return a / b;
			default:
				throw new IllegalArgumentException("Unsupported operator: " + op);
		}
	}

	private static void runInteractive() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Basic Calculator (type 'exit' to quit)");
		while (true) {
			System.out.print("Enter first number: ");
			String firstToken = scanner.next();
			if (firstToken.equalsIgnoreCase("exit")) break;

			double a;
			try {
				a = Double.parseDouble(firstToken);
			} catch (NumberFormatException e) {
				System.out.println("Invalid number. Try again.");
				continue;
			}

			System.out.print("Enter operator (+ - * /): ");
			String op = scanner.next();

			System.out.print("Enter second number: ");
			String secondToken = scanner.next();
			if (secondToken.equalsIgnoreCase("exit")) break;

			double b;
			try {
				b = Double.parseDouble(secondToken);
			} catch (NumberFormatException e) {
				System.out.println("Invalid number. Try again.");
				continue;
			}

			try {
				double result = compute(a, op, b);
				System.out.println("Result: " + result);
			} catch (IllegalArgumentException | ArithmeticException e) {
				System.out.println("Error: " + e.getMessage());
			}
		}
		System.out.println("Goodbye!");
		scanner.close();
	}

	public static void main(String[] args) {
		if (args.length == 0) {
			runInteractive();
			return;
		}

		if (args.length != 3) {
			printUsage();
			return;
		}

		try {
			double a = Double.parseDouble(args[0]);
			String op = args[1];
			double b = Double.parseDouble(args[2]);
			double result = compute(a, op, b);
			System.out.println(result);
		} catch (NumberFormatException e) {
			System.out.println("Invalid number: " + e.getMessage());
			printUsage();
		} catch (IllegalArgumentException | ArithmeticException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
}


