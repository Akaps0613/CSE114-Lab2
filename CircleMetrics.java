package Lab2;

public class CircleMetrics {
	public static void main(String[] args) {
		double radius = 5.5;
		double perimeter = 2 * radius * Math.PI;
		double area = radius * radius * Math.PI;
		System.out.printf("Perimeter of this Circle : %.2f\n",perimeter);
		System.out.printf("Area of this circle : %.2f\n",area);
	}
}
