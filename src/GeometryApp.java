import java.util.Scanner;

interface Shape {
    double getArea();
}

class Parallelogram implements Shape {
    private double a; // основа
    private double h; // висота

    public Parallelogram(double a, double h) {
        this.a = a;
        this.h = h;
    }

    @Override
    public double getArea() {
        return a * h; // площа паралелограма
    }
}

class Trapezium implements Shape {
    private double c;
    private double d;
    private double h;

    public Trapezium(double c, double d, double h) {
        this.c = c;
        this.d = d;
        this.h = h;
    }

    @Override
    public double getArea() {
        return 0.5 * (c + d) * h;
    }
}

public class GeometryApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть основу паралелограма: ");
        double a = scanner.nextDouble();
        System.out.print("Введіть висоту паралелограма: ");
        double hParallelogram = scanner.nextDouble();

        System.out.print("Введіть верхню основу трапеції: ");
        double c = scanner.nextDouble();
        System.out.print("Введіть нижню основу трапеції: ");
        double d = scanner.nextDouble();
        System.out.print("Введіть висоту трапеції: ");
        double hTrapezium = scanner.nextDouble();

        Shape parallelogram = new Parallelogram(a, hParallelogram);
        Shape trapezium = new Trapezium(c, d, hTrapezium);

        System.out.println("Площа паралелограма: " + parallelogram.getArea());
        System.out.println("Площа трапеції: " + trapezium.getArea());

        scanner.close();
    }
}
