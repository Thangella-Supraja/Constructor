
package com.example;

public class Main {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount("123456789", "9669", 5000.0);

        Login login = new Login();

        login.login(bankAccount);
    }
}