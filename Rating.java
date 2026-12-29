import java.util.Scanner;

class Rating {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your rating : ");
        int rating = scanner.nextInt();

        if (rating > 5000 && rating <= 25000) {
            System.out.println("Good");
        } else if (rating > 25000 && rating <= 45000) {
            System.out.println("Better");
        } else if (rating > 45000 && rating <= 75000) {
            System.out.println("Best");
        } else if (rating > 75000) {
            System.out.println("Out of the world");
        } else {
            System.out.println("Invalid rating");
        }
    }
}

