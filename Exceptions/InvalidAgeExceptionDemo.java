package Exception;

class InvalidAgeException extends Exception {

    public InvalidAgeException(String message) {
        super(message);
    }
}

class StudentService {

    public void validateAge(int age) throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException(
                "You are not eligible for registration"
            );
        } 
        else {
            System.out.println("Registration Completed Successfully");
        }
    }
}

public class InvalidAgeExceptionDemo {

    public static void main(String[] args) {

        StudentService service = new StudentService();

        try {
            service.validateAge(22);
        }
        catch (InvalidAgeException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
