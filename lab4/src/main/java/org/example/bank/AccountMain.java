package org.example.bank;

import java.util.Scanner;

public class AccountMain {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Bank account = new Bank();
        account.getBalance();
        System.out.println("Your balance is: "+account.getBalance());
        account.deposit(500);
        System.out.println("Balance after deposit: "+account.getBalance());
        account.withdraw(432);
        System.out.println("Balance after withdraw: "+account.getBalance());
    }
}
