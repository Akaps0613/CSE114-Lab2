package Lab2;

import java.util.Scanner;

public class Celsius2Fahrenheit {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter a degree in Celsius: ");
		double celsius = scanner.nextDouble();
		double fahrenheit = (9.0 / 5) * celsius + 32;
		System.out.printf("%.0f in Celsius is %.1f in Fahrenheit", celsius, fahrenheit);

	}

}
