
package Exception;

import java.util.Scanner;

// Custom Exception
class InvalidPasswordException extends Exception {
    
    public InvalidPasswordException(String msg) {
        super(msg);
    }
}

public class PasswordValidation {

    static void validatePassword(String password) throws InvalidPasswordException {
        
        if (password.length() < 8) {
            throw new InvalidPasswordException("Password must contain at least 8 characters");
        }
        
        System.out.println("Password accepted!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your password:");
        String password = sc.nextLine();

        try {
            validatePassword(password);
        }
        catch (InvalidPasswordException e) {
            System.out.println(e.getMessage());
        }
    }
}
