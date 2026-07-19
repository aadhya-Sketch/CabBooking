import java.util.List;
import java.util.ArrayList;

class NoCabAvailableException extends Exception {
    NoCabAvailableException(String msg) {
        super(msg);
    }
}

class Driver {
    String name;
    Driver(String name) {
        this.name = name;
    }
}

class Customer {
    String name;
    Customer(String name) {
        this.name = name;
    }
}

class Cab {
    String cabId;
    Driver driver;
    boolean available = true;
    double rate;

    Cab(String cabId, Driver driver, double rate) {
        this.cabId = cabId;
        this.driver = driver;
        this.rate = rate;
    }
}

public class Main {
    static List<Cab> cabs = new ArrayList<>();

    static void bookCab(Customer customer, double distance) throws NoCabAvailableException {
        for (Cab cab : cabs) {
            if (cab.available) {
                cab.available = false;
                double fare = 50 + distance * cab.rate;
                System.out.println(customer.name + " booked " + cab.cabId
                        + " (driver: " + cab.driver.name + "), Fare: " + fare);
                return;
            }
        }
        throw new NoCabAvailableException("No cabs available!");
    }

    public static void main(String[] args) {
        cabs.add(new Cab("Cab1", new Driver("Ramesh"), 10));
        cabs.add(new Cab("Cab2", new Driver("Suresh"), 12));

        try {
            bookCab(new Customer("Alice"), 10);
            bookCab(new Customer("Bob"), 5);
            bookCab(new Customer("Charlie"), 8); 
        } catch (NoCabAvailableException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}