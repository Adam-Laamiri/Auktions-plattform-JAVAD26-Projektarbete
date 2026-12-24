import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello and welcome to the bidding!");
        System.out.println("What do you want to do today?");
        System.out.println("Press A. to see all of our products");
        System.out.println("Press B. to see your profile");
        System.out.println("Press C. to exit!");


        Scanner scanner = new Scanner(System.in);
        String choice = scanner.nextLine().toUpperCase();

        switch (choice){

            case "A":
                System.out.println("Welcome to the bidding page!\n");
                break;

            case "B":
                System.out.println("Welcome to the profile page!\n");
                break;

            case "C":
            break;

            default:
                System.out.println("You enterd an unvalid choice!");

        }
    }
}