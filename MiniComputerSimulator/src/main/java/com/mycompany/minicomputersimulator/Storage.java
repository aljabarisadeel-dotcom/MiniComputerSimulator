
package com.mycompany.minicomputersimulator;

public abstract class Storage {

    private String deviceName;
    private double totalCapacity;
    private double usedCapacity;

    public Storage(String deviceName, double totalCapacity) {

        if (deviceName == null || deviceName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid device name!");
        }

        if (totalCapacity <= 0) {
            throw new IllegalArgumentException("Invalid storage capacity!");
        }

        this.deviceName = deviceName;
        this.totalCapacity = totalCapacity;
        this.usedCapacity = 0;
    }

    public boolean storeData(double amount) {

        if (amount <= 0) {
            return false;
        }

        if (amount > getAvailableSpace()) {
            System.out.println("Not enough storage space!");
            return false;
        }

        usedCapacity += amount;
        return true;
    }

    public boolean removeData(double amount) {

        if (amount <= 0 || amount > usedCapacity) {
            return false;
        }

        usedCapacity -= amount;
        return true;
    }

    public double getAvailableSpace() {
        return totalCapacity - usedCapacity;
    }

    public void displayStorageInfo() {

        System.out.println("Device Name: " + deviceName);
        System.out.println("Total Capacity: " + totalCapacity + " GB");
        System.out.println("Used Capacity: " + usedCapacity + " GB");
        System.out.println("Available Space: " + getAvailableSpace() + " GB");
    }

    
    public abstract void readData();

    public abstract void writeData();

    public String getDeviceName() {
        return deviceName;
    }

    public double getTotalCapacity() {
        return totalCapacity;
    }

    public double getUsedCapacity() {
        return usedCapacity;
    }
}
