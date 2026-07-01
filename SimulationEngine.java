import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SimulationEngine {
    private List<Customer> customers;
    private int numCustomers = 100;
    private double minArrival = 0.5;
    private double maxArrival = 3.0;
    private double minService = 1.0;
    private double maxService = 4.0;
    private double totalWaitTime = 0;
    private double totalServiceTime = 0;
    private double totalSystemTime = 0;
    private double totalRunTime = 0;

    public SimulationEngine() {
        customers = new ArrayList<>();
    }

    public SimulationEngine(int numCustomers, double minArrival, double maxArrival, double minService, double maxService) {
        this.customers = new ArrayList<>();
        this.numCustomers = numCustomers;
        this.minArrival = minArrival;
        this.maxArrival = maxArrival;
        this.minService = minService;
        this.maxService = maxService;
    }

    public void run() {
        Random rand = new Random();
        double currentArrivalTime = 0;
        double previousServiceEnd = 0;

        for (int i = 0; i < numCustomers; i++) {
            // Generate distributions using custom Uniform bounds
            double iat = minArrival + (maxArrival - minArrival) * rand.nextDouble();
            double st = minService + (maxService - minService) * rand.nextDouble();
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