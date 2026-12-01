
package polymorphism;

public class ElectricityBill {

    // Method 1: Only units
    public void calculateBill(int units) {
        double bill = units * 8;

        System.out.println("Total Bill: Rs." + bill);
    }

    // Method 2: Units + Service Charge
    public void calculateBill(int units, double serviceCharge) {
        double bill = units * 8;
        double finalBill = bill + serviceCharge;

        System.out.println("Bill with Service Charge: Rs." + finalBill);
    }

    // Method 3: Units + Service Charge + Tax
    public void calculateBill(int units, double serviceCharge, double tax) {
        double bill = units * 8;
        double amount = bill + serviceCharge;

        double taxAmount = amount * tax / 100;

        double finalBill = amount + taxAmount;

        System.out.println("Final Bill with Tax: Rs." + finalBill);
    }

    public static void main(String[] args) {

        ElectricityBill eb = new ElectricityBill();

        eb.calculateBill(100);

        eb.calculateBill(100, 50.0);

        eb.calculateBill(100, 50.0, 18.0);
    }
}
