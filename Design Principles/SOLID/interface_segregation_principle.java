// Interface Segregation Principle

// Applies to interfaces rather than classes
// Responsibilities are segregated
// AVOID FAT Interfaces

// Bad Code

interface Machine {
    void print();
    void scan();
    void fax();
}

class AllInOnePrinter implements Machine {
    @Override
    public void print() {

    }

    @Override
    public void scan() {
        
    }

    @Override
    public void fax() {
        
    }
}

class BasicPrinter implements Machine {
    @Override
    public void print() {

    }

    @Override
    public void scan() {
        throw UnsupportedOperationException("cannot scan");
    }

    @Override
    public void fax() {
        public void scan() {
            throw UnsupportedOperationException("cannot fax");
        }
    }
}



// Good Code
interface Printer {
    void print();
}

interface Scanner {
    void scan();
}

interface FaxMachine {
    void fax();
}

class BasicPrinter implements Printer {
    @Override
    public void print() {

    }
}

class AllInOnePrinter implements Printer, Scanner, FaxMachine {
    @Override
    public void print() {

    }

    @Override
    public void scan() {
        
    }

    @Override
    public void fax() {
        
    }
}