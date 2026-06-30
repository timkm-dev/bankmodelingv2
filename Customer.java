// File: Customer.java
public class Customer {
private int id;
private double interArrivalTime;
private double arrivalTime;
private double serviceTime;
private double serviceStartTime;
private double serviceEndTime;
private double waitTime;
private double systemTime;
public Customer(int id, double interArrivalTime, double serviceTime) {
this.id = id;
this.interArrivalTime = interArrivalTime;
this.serviceTime = serviceTime;
}// Setters for the calculated times
public void setArrivalTime(double arrivalTime) { this.arrivalTime = arrivalTime; }
public void setServiceStartTime(double serviceStartTime) { this.serviceStartTime =
serviceStartTime; }
public void setServiceEndTime(double serviceEndTime) { this.serviceEndTime =
serviceEndTime; }
public void setWaitTime(double waitTime) { this.waitTime = waitTime; }
public void setSystemTime(double systemTime) { this.systemTime = systemTime; }
// Getters
public int getId() { return id; }
public double getInterArrivalTime() { return interArrivalTime; }
public double getArrivalTime() { return arrivalTime; }
public double getServiceTime() { return serviceTime; }
public double getServiceStartTime() { return serviceStartTime; }
public double getServiceEndTime() { return serviceEndTime; }
public double getWaitTime() { return waitTime; }
public double getSystemTime() { return systemTime; }
}