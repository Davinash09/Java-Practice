
package Abstraction;

abstract class Restaurant {

    String name;
    String location;

    Restaurant(String name, String location) {
        this.name = name;
        this.location = location;
    }

    // Common method
    public void displayDetails() {
        System.out.println("Restaurant Name: " + name);
        System.out.println("Location: " + location);
    }

    // Abstract method
    abstract void prepareFood();
}

// Child class 1
class PizzaRestaurant extends Restaurant {

    PizzaRestaurant(String name, String location) {
        super(name, location);
    }

    @Override
    void prepareFood() {
        System.out.println("Preparing Pizza using an oven.");
    }
}

// Child class 2
class BiryaniRestaurant extends Restaurant {

    BiryaniRestaurant(String name, String location) {
        super(name, location);
    }

    @Override
    void prepareFood() {
        System.out.println("Preparing Biryani using traditional spices.");
    }
}

// Child class 3
class Bakery extends Restaurant {

    Bakery(String name, String location) {
        super(name, location);
    }

    @Override
    void prepareFood() {
        System.out.println("Preparing cakes and pastries by baking.");
    }
}

// Main class
public class FoodDelivery {

    public static void main(String[] args) {

        // Runtime polymorphism
        Restaurant r;

        r = new PizzaRestaurant("Dominos", "Hyderabad");
        r.displayDetails();
        r.prepareFood();

        System.out.println("-------------------");

        r = new BiryaniRestaurant("Paradise", "Secunderabad");
        r.displayDetails();
        r.prepareFood();

        System.out.println("-------------------");

        r = new Bakery("Karachi Bakery", "Hyderabad");
        r.displayDetails();
        r.prepareFood();
    }
}
