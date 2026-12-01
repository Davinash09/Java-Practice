
package polymorphism;

public class RoomBooking {

    String customerName;
    String roomType;
    int days;

    // Default room rate
    double defaultRate = 2000;

    // Constructor 1: Customer name only
    public RoomBooking(String customerName) {
        this.customerName = customerName;
        this.roomType = "Standard";
        this.days = 1;
    }

    // Constructor 2: Customer name and room type
    public RoomBooking(String customerName, String roomType) {
        this.customerName = customerName;
        this.roomType = roomType;
        this.days = 1;
    }

    // Constructor 3: Customer name, room type and days
    public RoomBooking(String customerName, String roomType, int days) {
        this.customerName = customerName;
        this.roomType = roomType;
        this.days = days;
    }

    // Method 1: Default room rate
    public void calculateBill() {
        double bill = defaultRate * days;
        System.out.println("Total Bill: Rs." + bill);
    }

    // Method 2: Custom room rate
    public void calculateBill(double roomRate) {
        double bill = roomRate * days;
        System.out.println("Total Bill: Rs." + bill);
    }

    // Method 3: Custom room rate and discount
    public void calculateBill(double roomRate, double discount) {
        double bill = roomRate * days;

        double discountAmount = bill * discount / 100;

        double finalBill = bill - discountAmount;

        System.out.println("Final Bill: Rs." + finalBill);
    }

    // Display booking details
    public void displayBooking() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Type: " + roomType);
        System.out.println("Number of Days: " + days);
    }

    public static void main(String[] args) {

        // Constructor 1
        RoomBooking r1 = new RoomBooking("Davinash");

        // Constructor 2
        RoomBooking r2 = new RoomBooking("Ravi", "Deluxe");

        // Constructor 3
        RoomBooking r3 = new RoomBooking("Krishna", "Luxury", 5);

        System.out.println("===== Booking 1 =====");
        r1.displayBooking();
        r1.calculateBill();

        System.out.println("\n===== Booking 2 =====");
        r2.displayBooking();
        r2.calculateBill(3000);

        System.out.println("\n===== Booking 3 =====");
        r3.displayBooking();
        r3.calculateBill(5000, 10);
    }
}
