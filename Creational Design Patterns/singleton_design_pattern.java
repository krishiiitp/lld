// Singleton Design Pattern
//Goal is to have one & only one instance of something (eg) DB connection, Logger, Configuration Manager)

// Bad Code

public class Logger {
    public void log(String message) {
        System.out.println("Log: " + message);
    }
}

public class Application {
    public void run() {
        Logger logger = new Logger();
        logger.log("application started!");
    }
}

public class UserService {
    public void login(String username) {
        Logger logger = new Logger();
        logger.log("User " + username + " logged in!");
    }
}

// Problem: multiple instances of logger
// each time run()/login() method is called, new logger instance is created


// Good Code: (need to use synchronized block for thread-safety)

public class Logger {
    private static Logger logger = null;
    private Logger () {

    } // private constructor to prevent external instantiation

    // public static synchronized Logger getLogger() {
    //     if (logger == null) {
    //         logger = new Logger();
    //     }
    //     return logger;
    // }

    // better synchronization technique for better performance
    // this uses Double-Checked Locking
    public static Logger getLogger() {
        if (logger == null) {
            synchronized (Logger.class) {
                if (logger == null) {
                    logger = new Logger();
                }
            }
        }
        return logger;
    }

    public void log(String message) {
        System.out.println("Log: " + message);
    }
}

public class Application {
    public void run() {
        Logger logger = Logger.getLogger();
        logger.log("application started!");
    }
}

public class UserService {
    public void login(String username) {
        Logger logger = Logger.getLogger();
        logger.log("User " + username + " logged in!");
    }
}