
package com.mycompany.minicomputersimulator;

public class HDD extends Storage {

    public HDD(String deviceName, double totalCapacity) {
        super(deviceName, totalCapacity);
    }

    @Override
    public void readData() {
        System.out.println("Reading data from HDD...");
        System.out.println("HDD Read Speed: 100 MB/s");
    }

    @Override
    public void writeData() {
        System.out.println("Writing data to HDD...");
        System.out.println("HDD Write Speed: 80 MB/s");
    }

    @Override
    public void displayStorageInfo() {
        System.out.println("\n--- HDD Information ---");
        super.displayStorageInfo();
        System.out.println("Storage Type: Hard Disk Drive");
    }
}
