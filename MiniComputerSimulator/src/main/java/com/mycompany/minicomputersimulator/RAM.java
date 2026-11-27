
package com.mycompany.minicomputersimulator;
public class RAM {

    private double totalCapacity;
    private double usedMemory;


    public RAM(double totalCapacity) {
        if (totalCapacity <= 0) {
            throw new IllegalArgumentException("Invalid RAM capacity!");
        }

        this.totalCapacity = totalCapacity;
        this.usedMemory = 0;
    }

  
    public boolean allocateMemory(double amount) {

        if (amount <= 0) {
            return false;
        }

        if (amount > getAvailableMemory()) {
            System.out.println("Not enough RAM available!");
            return false;
        }

        usedMemory += amount;
        return true;
    }


    public boolean releaseMemory(double amount) {

        if (amount <= 0 || amount > usedMemory) {
            return false;
        }

        usedMemory -= amount;
        return true;
    }


    public double getAvailableMemory() {
        return totalCapacity - usedMemory;
    }

    // Display RAM information
    public void displayMemoryInfo() {
        System.out.println("Total RAM: " + totalCapacity + " GB");
        System.out.println("Used RAM: " + usedMemory + " GB");
        System.out.println("Available RAM: " + getAvailableMemory() + " GB");
    }

    public double getTotalCapacity() {
        return totalCapacity;
    }

    public double getUsedMemory() {
        return usedMemory;
    }
}


