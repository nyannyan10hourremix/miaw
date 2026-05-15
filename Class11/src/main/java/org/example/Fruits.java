package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Fruits {
    static void main() {
        fruits();
    }
    static void fruits(){
        Scanner sc = new Scanner(System.in);
        ArrayList<String> fruits = new ArrayList<>();
        System.out.println("=== Fruits ===");
        boolean adding = true ;
        while(adding){
            System.out.print("Add fruits: ");
            String fruit = sc.nextLine();
            fruits.add(fruit);
            System.out.println(fruit+" added!");
            System.out.println("Do you wanna add more fruits? (yes/no) ");
            String answer = sc.nextLine().trim().toLowerCase();
            if(answer.equals("no")){
                adding = false;
            }
        } System.out.println("Yours list: "+fruits);
        boolean menu = true;
        while(menu){
            System.out.println("What do you want next?");
            System.out.println("1. Add one more fruit");
            System.out.println("2. Delete one fruit from the list");
            System.out.println("3. Exit");
            System.out.println("Choose option (1/2/3)");
            String choice = sc.nextLine();
            switch (choice){
                case "1"->{
                    System.out.print("Add new fruit: ");
                    String fruit = sc.nextLine();
                    fruits.add(fruit);
                    System.out.println(fruit+" added!");
                } case "2"->{
                    System.out.print("Type here the fruit u wanna delete: ");
                    String fruit = sc.nextLine();
                    fruits.remove(fruit);
                    System.out.println(fruit+" succesfully removed!");
                } case "3"->{
                    menu = false;
                }default -> {
                    System.out.println("Wrong operation! Try again");
                }
            }
        }
    }
}
