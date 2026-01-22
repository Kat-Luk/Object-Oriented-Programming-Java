package main;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Please, name the zoo:");
        String name = scanner.nextLine();
        Zoo zoo = new Zoo(name);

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
                System.out.println("What species?");
                String species = scanner.nextLine();
                System.out.println("Enter the name of the animal:");
                String nameAnimal = scanner.nextLine();
                System.out.println("Enter the age of the animal:");
                String age = scanner.nextLine();
                zoo.addAnimal(species, nameAnimal, age);

            } else if (choice == 2) {
                zoo.listAnimals();
            } else if (choice == 3) {
                System.out.println("How many laps?");
                String input = scanner.nextLine();
                if(input.isEmpty()) {
                    System.out.println("Wrong input value.");
                    continue;
                } else {
                    int laps = Integer.parseInt(input);
                    zoo.runAnimals(laps);
                }
            } else {
                System.out.println("Wrong input value");
            }
        } 
scanner.close();
    }
    public static void printMenu() {
        System.out.println("1) Create a new animal, 2) List all animals, 3) Run animals, 0) End the program");
    }
}
