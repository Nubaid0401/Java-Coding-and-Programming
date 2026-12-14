import java.util.Scanner;

class EvenOrOdd {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a number as you like: ");
        int num = scn.nextInt();

        if (num % 2 == 0) {
            System.out.println(num + " is an even number.");
        } else {
            System.out.println(num + " is an odd number.");
        }

        System.out.println("Thank you for using the program!");
    }
}

