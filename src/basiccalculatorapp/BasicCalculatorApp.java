package basiccalculatorapp;

import java.util.Scanner;

/**
 *
 * @author sibus
 */
public class BasicCalculatorApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your first Number");
        double firstNumber = sc.nextDouble();

        System.out.println("Enter your second Number");
        double secNumber = sc.nextDouble();

        System.out.println("Enter desired operation(+, -, *, /)");
        String operation = sc.next();

        double output = 0;
        if (operation.equals("+")) 
        {
            output = add(firstNumber, secNumber);
        } 
        else if (operation.equals("-")) 
        {
            output = subtract(firstNumber, secNumber);
        }
        else if (operation.equals("*")) 
        {
            output = multiply(firstNumber, secNumber);
        }
        else if (operation.equals("/")) 
        {
            output = divide(firstNumber, secNumber);
        }
        else
        {
            System.out.println(operation + " is an invalid operation"); 
            return;
        }
        
        System.out.println(firstNumber + " " + operation + " " + secNumber + " = " + output);
    }
    

    public static double add(double firstNumber, double secNumber) {
        return firstNumber + secNumber;
    }


    public static double subtract(double firstNumber, double secNumber) {
        return firstNumber - secNumber;
    }


    public static double multiply(double firstNumber, double secNumber) {
        return firstNumber * secNumber;
    }

   
    public static double divide(double firstNumber, double secNumber) {
        if (secNumber == 0) {
            System.err.println("Error: Division by zero is not allowed.");
        }
        return firstNumber / secNumber;
    }

}
