package com.studyassistant;
import java.util.Scanner;
class Main {
    public static void main(String [] args) {
        Scanner obj = new Scanner(System.in);

        System.out.println("============================");
        System.out.println("\t\tAI STUDY ASSISTANT");
        System.out.println("============================");

        boolean running = true;
        while(running) {
            System.out.println("\nMAIN MENU");
            System.out.println("1. Register (if you are new)");
            System.out.println("2. Login (welcome back)");
            System.out.println("3. Exit");

            System.out.print("\nEnter your choice : ");
            int choice = obj.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.println("Registration module coming soon");
                }
                case 2 -> {
                    System.out.println("Login module coming soon");
                }
                case 3 -> {
                    System.out.println("Thank you for using AI Study Assistant!");
                    running = false;
                }
                default -> {
                    System.out.println("Invalid choice. Please try again.");
                }
            }
        }
        obj.close();
    }
}
