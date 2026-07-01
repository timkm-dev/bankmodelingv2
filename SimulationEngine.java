import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SimulationEngine {
    private List<Customer> customers;
    private int numCustomers = 100;
    private double totalWaitTime = 0;
    private double totalServiceTime = 0;
    private double totalSystemTime = 0;
    private double totalRunTime = 0;

    public SimulationEngine() {
        customers = new ArrayList<>();
    }

    public void run() {
        Random rand = new Random();
        double currentArrivalTime = 0;
        double previousServiceEnd = 0;

        for (int i = 0; i < numCustomers; i++) {
            // Generate distributions
            double iat = 0.5 + (3.0 - 0.5) * rand.nextDouble();
            double st = 1.0 + (4.0 - 1.0) * rand.nextDouble();
            Customer c = new Customer(i + 1, iat, st);
            
            currentArrivalTime += iat;
            c.setArrivalTime(currentArrivalTime);

            // Calculate Start Time
            double start = (i == 0) ? c.getArrivalTime() : Math.max(c.getArrivalTime(), previousServiceEnd);
            c.setServiceStartTime(start);

            // Calculate End, Wait, and System Time
            double end = start + st;
            c.setServiceEndTime(end);
            c.setWaitTime(start - c.getArrivalTime());
            c.setSystemTime(end - c.getArrivalTime());

            // Add to totals
            totalWaitTime += c.getWaitTime();
            totalServiceTime += st;
            totalSystemTime += c.getSystemTime();
            
            previousServiceEnd = end;
            totalRunTime = end;
            customers.add(c);
        }
    }

    // Getters for the UI to retrieve the data
    public List<Customer> getCustomers() {
        return customers;
    }

    public double getAvgWaitTime() {
        return totalWaitTime / numCustomers;
    }

    public double getAvgServiceTime() {
        return totalServiceTime / numCustomers;
    }

    public double getAvgSystemTime() {
        return totalSystemTime / numCustomers;
    }

    public double getUtilization() {
        return (totalServiceTime / totalRunTime) * 100;
    }
}