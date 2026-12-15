public class MathOperations {
    public static void main(String[] args) {
        System.out.println(add(5, 3));
        System.out.println(subtract(10, 4));
        System.out.println(multiply(6, 7));
        System.out.println(divide(12, 4));
        System.out.println(findMax(15, 20));
        System.out.println(difference(-25, 10));
        System.out.println(squareArea(5));
        System.out.println("Периметр квадрата " + squarePerimeter(6));
        System.out.println(convertSecondsToMinutes(117));
        System.out.println(averageSpeed(0, 0));
        System.out.println(findHypotenuse(-3, 4));
        System.out.println(findHypotenuse2(-3, 4));
        System.out.println(circleCircumference(5));
        System.out.println(calculatePercentage(-100, 50));
        System.out.println(celsiusToFahrenheit(-30.6));

    }
    public static double fahrenheitToCelsius(double f) {
        return (5.0 / 9) * (f - 32);
    }
    public static double celsiusToFahrenheit(double c) {
        return (9.0 / 5) * c + 32;
    }
    public static double calculatePercentage(double total, double part) {
        if (total <= 0 || part <= 0) {
            System.out.println("Аргумент не может быть отрицательным или равным нулю");
        }
        return (part / total) * 100;
    }
    public static double circleCircumference(double radius) {
        return 2 * Math.PI * radius;
    }
    public static double findHypotenuse(double a, double b) {
        if (a <= 0 || b <= 0) {
            System.out.println("Аргумент не может быть отрицательным или равным нулю");
            return 0;
        } else {
            return Math.sqrt(a * a + b * b); }
    }

    public static double findHypotenuse2(double a, double b) {
            double c = Math.abs(a);
            double d = Math.abs(b);
            return Math.sqrt(c * c + d * d);
    }
    public static double averageSpeed(double distance, double time) {
        if (time == 0) {
            System.out.println("Ошибка: деление на ноль");
            return 0;
        }
        return distance / time;
    }
    public static double convertSecondsToMinutes(int seconds) {
        return seconds / 60.0;
    }
    public static int squarePerimeter(int side) {
        return 4 * side;
    }
    public static int squareArea(int side) {
        return side * side;
    }
    public static int difference(int x, int y) {
        return Math.abs(x - y);
    }
    public static int findMax(int a, int b) {
        return Math.max(a, b);
    }

    public static double divide(int x, int y) {
        return (double)x / y;
    }
    public static int multiply(int x, int y) {
        return x * y;
    }

    public static int subtract(int x, int y) {
        return x - y;
    }

    public static int add(int a, int b) {
        return a + b;
    }
}
