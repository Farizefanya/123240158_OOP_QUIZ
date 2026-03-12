/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package spent;

/**
 *
 * @author Lab Informatika
 * 
 */

import account.Account;
import account.InvestmentAccount;
import account.SavingAccount;
import java.util.Scanner; // Import the Scanner class

public class BankSystem {

    public static void main(String[] args) {
        try {
        System.out.println("===SPENT DIGITAL===");
        System.out.println("1. Make Deposit");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Create new account");
        System.out.println("4. Transfer Money");

        // Create a Scanner object to read from standard input
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a menu:");
        int menu = scanner.nextInt();
        System.out.println("int:"+ menu);// Read an integer
        if(menu == 1) {
            
        }else if(menu == 2) {
            
        }
        
//        Account[] accounts = {
//            new InvestmentAccount();
//            new SavingAccount();
//            new valasAccount();
//        }
        System.out.println("Enter a double:");
        double doubleValue = scanner.nextDouble(); // Read a double
        // Consume the remaining newline character left by nextDouble()
        scanner.nextLine();
        System.out.println("Enter a string:");
        String stringValue = scanner.nextLine(); 
        // Close the scanner when no more input is needed
        scanner.close();
//        System.out.println("Int: " + intValue);
        System.out.println("Double: " + doubleValue);
        System.out.println("String: " + stringValue);
        } catch (Exception e) {
            System.out.println("Program Error: " + e.getMessage());
        }
    }
    
}
