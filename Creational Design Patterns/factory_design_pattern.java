// Factory Design Pattern

// Traditional Approach

public interface Vehicle {
    void start();
    void stop();
}

public class Car implements Vehicle {
    public void start() {

    }

    public void stop() {

    }
}

public class Truck implements Vehicle {
    public void start() {

    }

    public void stop() {

    }
}

public class Bike implements Vehicle {
    public void start() {

    }

    public void stop() {

    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle vehicle1 = new Car();
        vehicle1.start();
        vehicle1.stop();

        Vehicle vehicle2 = new Truck();
        vehicle2.start();
        vehicle2.stop();

        Vehicle vehicle3 = new Bike();
        vehicle3.start();
        vehicle3.stop();
    }
}

// Ugly Code

public class Main {
    public static void main(String[] args) {
        String vehicleType = "Truck"; // imagine this value is dynamic
        Vehicle vehicle;
        if (vehicleType.equals("Car")) {
            vehicle = new Car();
        } else if (vehicleType.equals("Truck")) {
            vehicle = new Truck();
        } else if (vehicleType.equals("Bike")) {
            vehicle = new Bike();
        } else{
            throw new IllegalArgumentException("unknown vehicle type");
        }

        vehicle.start();
        vehicle.stop();
    }
}



// Code: Factory Design Pattern

public interface Vehicle {
    void start();
    void stop();
}

public class Car implements Vehicle {
    public void start() {

    }

    public void stop() {

    }
}

public class Truck implements Vehicle {
    public void start() {

    }

    public void stop() {

    }
}

public class Bike implements Vehicle {
    public void start() {

    }

    public void stop() {

    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle vehicle1 = new Car();
        vehicle1.start();
        vehicle1.stop();

        Vehicle vehicle2 = new Truck();
        vehicle2.start();
        vehicle2.stop();

        Vehicle vehicle3 = new Bike();
        vehicle3.start();
        vehicle3.stop();
    }
}

public class VehicleFactory {
    public static Vehicle getVehicle(String vehicleType) {
        if (vehicleType.equals("Car")) {
            return new Car();
        } else if (vehicleType.equals("Truck")) {
            return new Truck();
        } else if (vehicleType.equals("Bike")) {
            return new Bike();
        } else{
            throw new IllegalArgumentException("unknown vehicle type");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle vehicle1 = VehicleFactory.getVehicle("Car");
        vehicle1.start();
        vehicle1.stop();
        Vehicle vehicle2 = VehicleFactory.getVehicle("Truck");
        vehicle2.start();
        vehicle2.stop();
        Vehicle vehicle3 = VehicleFactory.getVehicle("Bike");
        vehicle3.start();
        vehicle3.stop();
    }
}