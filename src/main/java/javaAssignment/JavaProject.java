package javaAssignment;

import java.util.Scanner;

public class JavaProject {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("NumbersDescending from 10 to 1 is ");
        printNumbersDescending();  // calling method

        // print EvenOrOddNumbers
        printEvenOrOdd();

        // print number and check if positive or negitive or zero
        int number;
        System.out.println("Enter number");
        number = input.nextInt();
        System.out.println(checkNumberType(number));

        //sum function
        int Num1, Num2, sum;
        System.out.println("Enter two number");
        Num1 = input.nextInt();
        Num2 = input.nextInt();
        System.out.println("Sum = " + calculateSum(Num1, Num2));

        // menu
        int option;
        System.out.println("choose option");
        do {
            System.out.println("1.print number from 10 to 1");
            System.out.println("2.Print Even Or Odd");
            System.out.println("3.Check Number Type");
            System.out.println("4.Calculate sum between two number");
            System.out.println("5.Exit");

            option=input.nextInt();
        switch (option){
                case 1:
                     printNumbersDescending();
                case 2:
                    printEvenOrOdd();
                    break;
                case 3:
                    System.out.println(checkNumberType(number));
                    break;
                case 4:
                    System.out.println(calculateSum(Num1, Num2));
                    break;
                case 5:
                    System.out.println("thank you for using programe ");
                    break;
                default:
                    System.out.println("invalid input ");
            }
        }
        while (option != 5);
    }


    public static void printNumbersDescending() // this method doesnot return value because i use void
    {
        int i;
        for (i = 10; i >= 1; i--) {
            System.out.println(i);
        }
    }

    public static void printEvenOrOdd() {
        int num;
        for (num = 1; num <= 10; num++) {
            if (num % 2 == 0) {
                System.out.println(num + "-> Even ");

            }
            if (num % 2 != 0) {
                System.out.println(num + "-> Odd ");
            }
        }
    }

    public static String checkNumberType(int number) //param is int number but will return string value
    {
        if (number > 0) {
            return "Positive";
        } else if (number < 0) {
            return "negitive";
        } else {
            return "Zero";

        }

    }

    public static int calculateSum(int Num1, int Num2) // functi0n is sum and i will get it two input (its type integer)and raturn integer value
    {
        int result;
        result = Num1 + Num2;
        return result;


    }
}



