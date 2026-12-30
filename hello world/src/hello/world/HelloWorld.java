/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hello.world;

import java.util.Scanner;

/**
 *
 * @author Andzani
 */
public class HelloWorld {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // using classes
        login();
        vote();
    }

    private static void login() {
        // Registration form
        // scanner method
        Scanner scanner = new Scanner(System.in);
        
        //name
        System.out.println("please enter your name");
        String name = scanner.nextLine();
        System.out.println("my name is : " + name );
        // surname
        System.out.println("please enter your surname");
        String surname = scanner.nextLine();
        System.out.println("my surname is : " + surname);
        
        // email
        System.out.println("please enter your email");
        String email = scanner.nextLine();
        System.out.println("my email is : " + email);
        // id
        System.out.println("please enter your id");
        String id = scanner.nextLine();
        //using if statement to decide on id
        if (id.matches("\\d") && id.length() <= 13){
            System.out.println("my id is : " + id);
        }
        else {
            System.out.println("your id is more than 13 digits, input new ID");
            id = scanner.nextLine();
        }
    }

    private static void vote() {
        // scanner method
        Scanner scanner = new Scanner(System.in);
        // id
        System.out.println("please enter your age");
        int age = scanner.nextInt();
        //if statement to check if a person qualify a person's age to vote
        if (age < 18){
            System.out.println("you do not qualify to vote");
        }
        if (age > 18){
            System.out.println("you qualify to vote");
        }
        
        // vote decide 
        System.out.println("------Your vote Means a lot to us------");
        System.out.println("1. ANC");
        System.out.println("2. DA");
        System.out.println("3. EFF");
        System.out.println("4. MA");
        System.out.println("5. ASA");
        
        System.out.println("select your option");
        int vote = scanner.nextInt();
        
        switch (vote) {
            case 1:
                System.out.println("congradulation you have select ANC");
                break;
            case 2:
                System.out.println("congradulation you have select DA");
                break;
            case 3:
                System.out.println("congradulation you have select EFF");
                break;
            case 4:
                System.out.println("congradulation you have select MA");
                break;
            case 5:
                System.out.println("congradulation you have select ASA");
                break;
            default:
                System.out.println("invalid slection");
        
        }
        
        
        
    }
    
}
