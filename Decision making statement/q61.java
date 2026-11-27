

//Question 61: Create a Java program to simulate a basic food ordering system using switch:
//1: Burger
//2: Pizza
//3: Pasta
//4: Sandwich
//Display the price for the selected item.



import java.util.Scanner;

public class q61 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Food Menu =====");
        System.out.println("1. Burger - rs 100");
        System.out.println("2. Pizza - rs 200");
        System.out.println("3. Pasta - rs 150");
        System.out.println("4. Sandwich - rs 80");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.println("You selected Burger.");
                System.out.println("Price = rs 100");
                break;

            case 2:
                System.out.println("You selected Pizza.");
                System.out.println("Price =  rs 200");
                break;

            case 3:
                System.out.println("You selected Pasta.");
                System.out.println("Price = rs 150");
                break;

            case 4:
                System.out.println("You selected Sandwich.");
                System.out.println("Price = rs 80");
                break;

            default:
                System.out.println("Invalid choice.");
        }

    }
}