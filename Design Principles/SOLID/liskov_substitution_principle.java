// Liskov Substitution Principle
// child class should SUBSTITUTE parent seamlessly

// Bad Code

class Vehicle {
    public voide startEngine() {
        // Engine starting logic
    }
}

class Car extends Vehicle {
    @Override
    public voide startEngine() {
        // Car-specific engine starting logic
    }
}

class Bicycle extends Vehicle {
    @Override
    public voide startEngine() {
        // Problem: Bicycles don't have engines!
        throw new UnsupportedOperationException("Bicycles don't have engines!");
    }
}

public class Main {
    public static void main(String[] args) {
        Vehicle car = new Car();
        Vehicle bicycle = new Bicycle();

        car.startEngine();
        try {
            bicycle.startEngine();
        } catch (UnsupportedOperationException e) {
            // handle exception (everywhere we write this code)
        }
    }
}



// Good Code

abstract class Vehicle {
    public void move() {

    }
}

abstract class EngineVehcile extends Vehicle {
    public voide startEngine() {
        // Engine starting logic
    }
}

class Car extends EngineVehcile {
    @Override
    public void startEngine() {

    }
}

class Bicycle extends NonEngineVehicle {
    // No need to implement engine-related methods
}

public class Main {
    public static void main(String[] args) {
        EngineVehcile car = new Car();
        car.startEngine();
        car.move();

        NonEngineVehicle bicycle = new Bicycle();
        bicycle.move();
    }
}