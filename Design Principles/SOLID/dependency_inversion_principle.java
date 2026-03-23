// Dependency Inversion Principle

// depend on interfaces rather than concrete classes (ensures Abstraction is there)
// promotes decoupled architecture

// Bad Code

class EmailNotifier {
    public void sendEmail(String message) {

    }
}

class OrderService {
    private EmailNotifier emailNotifier;
    private DatabaseLogger databaseLogger;
    private InventorySystem inventory;

    public OrderService () {
        // Direct dependencies on concrete implementations
        this.emailNotifier = new EmailNotifier();
        this.databaseLogger = new DatabaseLogger();
        this.inventory = new InventorySystem();
    }

    public void placeOrder(Order order) {
        // process order
        inventory.updateStock(order);
        emailNotifier.sendEmail("Order #" + order.getId() + " placed successfully");
        logger.logTransaction("Order placed: " + order.getId());
    }
}



// Good Code
interface NotificationService {
    void sendNotification(String message);
}

interface LoggingService {
    void logMessage(String message);
    void logError(String error);
}

interface InventoryService {
    void updateStock(Order order);
    boolean checkAvailability(Product product);
}

class EmailNotifier implements NotificationService {
    @Override
    public void sendNotification(String message) {
        // email specific implementation
    }
}

clss SMSNotifier implements NotificationService {
    @Override
    public void sendNotification(String message) {
        // SMS specific implementation
    }
}

class PushNotifier implements NotificationService {
    @Override
    public void sendNotification(String message) {
        // Push Notification specific implementation
    }
}

class DatabaseLogger implements LoggingService {
    @Override
    void logMessage(String message) {

    }

    @Override
    void logError(String error) {

    }
}

class OrderService {
    private final NotificationService notificationService;
    private final LoggingService loggingService;
    private final InventoryService inventoryService;

    // Constructor injection of dependencies
    public OrderService(NotificationService notificationService, LoggingService loggingService, InventoryService inventoryService) {
        this.notificationService = notificationService;
        this.loggingService = loggingService;
        this.inventoryService = inventoryService;
    }

    public void placeOrder(Order order) {
        if (inventoryService.checkAvailability(order.getProduct())) {
            inventoryService.updateStock(order);
            notificationService.sendNotification(
                "Order #" + order.getId() + " placed successfully!"
            );
            loggingService.logMessage("Order Processed Successfully: " + order.getId());
        } catch (Exception e) {
            loggingService.logError(
                "Error Processing Order: " + order.getId() + " -- " + e.getMessage();
            )
            throw e;
        }
    }
}

// Usage with dependency injection
NotificationService emailNotifier = new EmailNotifier();
LoggingService logger = new DatabaseLogger();
InventoryService inventory = new InventoryService();

OrderService orderService = new OrderService(emailNotifier, logger, inventory);



