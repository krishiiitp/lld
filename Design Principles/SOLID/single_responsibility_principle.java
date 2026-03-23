// Single Responsibility Principle (SRP)

// Bad Code -> Class with multiple responsibilities

class BreadBaker {
    public void bakeBread () {
        System.out.println("Baking high-quality bread...")
    }

    public void managerInventory() {
        System.out.println("Managing inventory...")
    }

    public orderSupplies() {
        System.out.println("Ordering supplies...")
    }

    public serveCustomer() {
        System.out.println("Serving customers...")
    }

    public void cleanBakery() {
        System.out.println("Cleaning the bakery...")
    }

    public static void main(String[] args) {
        BreadBaker baker = new BreadBaker();
        baker.bakeBread();
        baker.managerInventory();
        baker.orderSupplies();
        baker.serveCustomer();
        baker.cleanBakery();
    }
}

// SRP Compliant Code

class BreadBaker {
    public void bakeBread () {
        System.out.println("Baking high-quality bread...")
    }
}

class InventoryManager {
    public void managerInventory() {
        System.out.println("Managing inventory...")
    }
}

class SupplyOrder {
    public orderSupplies() {
        System.out.println("Ordering supplies...")
    }
}

class CustomerService {
    public serveCustomer() {
        System.out.println("Serving customers...")
    }
}

class BakeryCleaner {
    public void cleanBakery() {
        System.out.println("Cleaning the bakery...")
    }
}

public class Bakery {
    public static void main(String[] args) {
        BreadBaker baker = new BreadBaker();
        InventoryManager inventoryManager = new InventoryManager();
        SupplyOrder supplyOrder = new SupplyOrder();
        CustomerService customerService = new CustomerService();
        BakeryCleaner bakeryCleaner = new BakeryCleaner();

        baker.bakeBread();
        inventoryManager.managerInventory();
        supplyOrder.orderSupplies();
        customerService.serveCustomer();
        bakeryCleaner.cleanBakery();
    }
}

