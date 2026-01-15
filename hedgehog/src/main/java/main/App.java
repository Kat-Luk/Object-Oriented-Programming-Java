package main;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Hedgehog hedgehog = new Hedgehog();

        Boolean loop = true;
        while (loop == true) {
            printMenu();

            int choice;

            try {
                String input = scanner.nextLine();
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Wrong input value");
                continue;
            }

            if (choice == 0) {
                System.out.println("Thank you for using the program.");
                loop = false;
            } else if (choice == 1) {
                System.out.println("What does hedgehog say?");
                String message = scanner.nextLine();
                hedgehog.speak(message);
            } else if (choice == 2) {
                System.out.println("What is the name of the hedgehog:");
                String newName = scanner.nextLine();
                System.out.println("What is the age of the hedgehog:");
                if (!scanner.hasNextInt()) {
                    System.out.println("Wrong input value");
                    scanner.nextLine();
                    continue;
                } else {
                    int newAge = scanner.nextInt();
                    scanner.nextLine();
                    hedgehog = new Hedgehog(newName, newAge);
                }
            } else if (choice == 3) {
                System.out.println("How many laps?");
                String input = scanner.nextLine();
                if(input.isEmpty()) {
                    System.out.println("Wrong input value.");
                    continue;
                } else {
                    int laps = Integer.parseInt(input);
                    hedgehog.run(laps);
                }
            } else {
                System.out.println("Wrong input value");
            }
        } 
scanner.close();
    }

    public static void printMenu() {
        System.out.println("1) Make hedgehog talk, 2) Create new hedgehog, 3) Make hedgehog run, 0) Quit");
    }
}
