/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package louis.number2;

/**
 *
 * @author HP
 */
public class Insufficientfunds {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
    public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

public void withdraw(double amount) throws InsufficientFundsException {
        double balance = 0;
    if (balance < amount) {
        throw new InsufficientFundsException("Insufficient funds for withdrawal.");
    }
    balance -= amount;
}
}
