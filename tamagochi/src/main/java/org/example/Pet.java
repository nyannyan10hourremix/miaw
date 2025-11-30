package org.example;
import java.util.Scanner;

public class Pet {

    static String name;
    static int hunger;
    static int energy;
    static int mood;

        static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print(" ≽^•⩊•^≼ Give the name to your pet: ");
        name = sc.nextLine();
        System.out.println(" ฅ^>⩊<^ฅ Your pet's name is: "+name);
        hunger = 50;
        energy = 50;
        mood = 50;

        while (isAlive()) {
            printStatus();

            System.out.println("Choose one:");
            System.out.println("1 — Feed");
            System.out.println("2 — Play");
            System.out.println("3 — Make sleep");
            System.out.println("4 — Do nothing");
            System.out.println("5 — Exit");

            System.out.print("Your choice/ᐠ • ˕ •マ ? : ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: feed(); break;
                case 2: play(); break;
                case 3: sleep(); break;
                case 4: doNothing(); break;
                case 5:
                    System.out.println("You left the game.. ㅤ/ᐠ - ˕ -マ ");
                    return;
                default:
                    System.out.println("Error! Try again!");
            }

            if (hunger < 0) hunger = 0;
            if (hunger > 100) hunger = 100;

            if (energy < 0) energy = 0;
            if (energy > 100) energy = 100;

            if (mood < 0) mood = 0;
            if (mood > 100) mood = 100;
        }

        System.out.println("Your pet is dead.. GAME OVER!!!! ");
    }

    static boolean isAlive() {
        return hunger < 100 && energy > 0 && mood > 0;
    }

    static void printStatus() {
        System.out.println("Your pet's status: ");
        System.out.println("Name: " + name);
        System.out.println("Hunger: " + hunger);
        System.out.println("Energy: " + energy);
        System.out.println("Mood: " + mood);
    }

    static void feed() {
        hunger -= 20;
        mood += 5;
        energy +=10;
        System.out.println("≽^•⩊•^≼ ₊˚⊹♡");
    }

    static void play() {
        mood += 20;
        hunger += 10;
        energy -= 15;
        System.out.println("(^>⩊<^)⟆");
    }

    static void sleep() {
        energy += 25;
        hunger += 10;
        mood += 5;
        System.out.println("ᓚ₍⑅^- .-^₎ -ᶻ \uD835\uDDD3 \uD803\uDC01");
    }

    static void doNothing() {
        hunger += 5;
        mood -= 5;
        System.out.println("/ᐠ ◞ ᆺ ◟マ");
    }
}

