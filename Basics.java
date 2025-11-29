import java.util.Scanner;

public class Basics {
    public static void main(String[] args) {
    Scanner scanner =  new  Scanner(System.in);
 
    //     System.out.println("Hello, World!");

    //     int a = 5;
    //     int b = 10; 

    //     int sum = a + b;
    //     System.out.println("Sum: " + sum);

    //     String message = "Java Basics";
    //     System.out.println(message.replace("Basics", "Programming"));


    // System.out.println("Enter the first number:");
    // int c = scanner.nextInt();
    // System.out.println("Enter the second number:");
    // int d = scanner.nextInt();

    // int product = c * d;
    // System.out.println("Product: " + product);

    // double gpa = Double.parseDouble(scanner.nextLine());

    // System.out.println("GPA: " + gpa);

    System.out.println("Enter your name:");
    String name = scanner.nextLine();
    System.out.println("Hello, " + name + "!" + "Welcome to this calculator program.");
    System.out.println("Which operation would you like to perform? (add, subtract, multiply, divide)");
    String operation = scanner.nextLine();
    System.out.println("Alright, " + name + "You chose to " + operation + ".");
    System.out.print("Enter the first number:");
    double num1 = Double.parseDouble(scanner.nextLine());
    System.out.print("Enter the second number:");
    double num2 = Double.parseDouble(scanner.nextLine());
    
    // if (operation.equals("add")) {
    //    double addResult = num1 + num2;
    //     System.out.print("The result is: " + addResult); 
    // } else if (operation.equals("subtract")) {
    //     double subtractResult = num1 - num2;
    //     System.out.print("The result is: " + subtractResult);
    // } else if (operation.equals("multiply")) {
    //     double multiplyResult = num1 * num2;
    //     System.out.print("The result is: " + multiplyResult);
    // } else if (operation.equals("divide")) {
    //     if (num2 != 0) {
    //         double divideResult = num1 / num2;
    //         System.out.print("The result is: " + divideResult);
    //     } else {
    //         System.out.print("Error: Division by zero is not allowed.");
    //     }
    // } else {
    //     System.out.print("Error: Invalid operation selected.");

    // } 

    switch (operation) {
        case "add":
            double addResult = num1 + num2;
            System.out.print("The result is: " + addResult);
            break;
        case "subtract":
            double subtractResult = num1 - num2;
            System.out.print("The result is: " + subtractResult);
            break;
        case "multiply":
            double multiplyResult = num1 * num2;
            System.out.print("The result is: " + multiplyResult);
            break;
        case "divide":
            if (num2 != 0) {
                double divideResult = num1 / num2;
                System.out.print("The result is: " + divideResult);
            } else {
                System.out.print("Error: Division by zero is not allowed.");
            }
            break;
        default:
            break;
    }

    
    scanner.close();
    }
    
}
