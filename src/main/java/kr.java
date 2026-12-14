
//package koushik;

public class kr {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    public static void main(String[] args) {

        kr cal = new kr();

        System.out.println("Addition: " + cal.add(10, 5));
        System.out.println("Subtraction: " + cal.subtract(10, 5));
        System.out.println("Multiplication: " + cal.multiply(10, 5));
        System.out.println("Division: " + cal.divide(10, 5));
    }
}
