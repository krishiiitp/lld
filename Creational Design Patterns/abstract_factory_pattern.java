// Abstract Factory Pattern

// Problem Solved using Factory Design Pattern

public interface Vehicle {
    void start();
    void stop();
}

public class Honda implements Vehicle {
    public void start() {

    }

    public void stop() {

    }
}

public class Toyota implements Vehicle {
    public void start() {

    }

    public void stop() {

    }
}

public class BMW implements Vehicle {
    public void start() {

    }

    public void stop() {

    }
}

public class CarFactory {
    public Vehicle createVehicle(String brand) {
        if (brand.equals("Honda")) {
            return new Honda();
        } else if (brand.equals("Toyota")) {
            return new Toyota();
        } else if (brand.equals("BMW")) {
            return new BMW();
        } else {
            throw new IllegalArgumentException("unknown car brand");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        CarFactory carFactory = new CarFactory();
        Vehicle vehicle = factory.createVehicle("Honda");
        vehicle.start();
        vehicle.stop();
    }
}


// What if we have 20+ car brands, and logic to create objects for each
// is 20 lines each
// Also what if in future we want 100 car brands
// we will be modifying the same factory class
// that will violate Open/Closed Principle

//Solution: Abstract Factory Pattern

public interface Vehicle {
    void start();
    void stop();
}

public class Honda implements Vehicle {
    public void start() {

    }

    public void stop() {

    }
}

public class Toyota implements Vehicle {
    public void start() {

    }

    public void stop() {

    }
}

public class BMW implements Vehicle {
    public void start() {

    }

    public void stop() {

    }
}

public interface VehicleFactory {
    Vehicle createVehicle();
}

public class HondaFactory implements VehicleFactory {
    public Vehicle createVehicle() {
        return new Honda();
    }
}

public class ToyotaFactory implements VehicleFactory {
    public Vehicle createVehicle() {
        return new Toyota();
    }
}

public class BMWFactory implements VehicleFactory {
    public Vehicle createVehicle() {
        return new BMW();
    }
}

public class Main {
    public static void main(String[] args) {
        VehicleFactory hondaFactory = new VehicleFactory();
        Vehicle honda = hondaFactory.createVehicle();
        honda.start();
        honda.stop();
    }
}
