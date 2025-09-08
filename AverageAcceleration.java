package Lab2;

import java.util.Scanner;

public class AverageAcceleration {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the initial velociy(m/s) : ");
		double v0 = scanner.nextDouble();
		System.out.print("Enter the terminal velocity(m/s) : ");
		double v1 = scanner.nextDouble();
		System.out.print("Enter the t : ");
		double t = scanner.nextDouble();
		double acc = (v1 - v0) / t;
		System.out.printf("The average acceleration is %.4f", acc);

	}

}
