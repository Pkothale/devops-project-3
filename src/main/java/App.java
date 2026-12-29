public class App {

    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static void main(String[] args) {
        System.out.println("Welcome to DevOps Project 3");
        System.out.println("Enterprise CI/CD Pipeline");
        System.out.println("Created by Prashant Kothale");
        System.out.println("Addition: " + add(20, 10));
        System.out.println("Subtraction: " + subtract(20, 10));
        System.out.println("Multiplication: " + multiply(20, 10));
        System.out.println("Automatic CI/CD Trigger Successful");
    }
}
