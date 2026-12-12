
package com.mycompany.minicomputersimulator;

public class SSD extends Storage {

    public SSD(String deviceName, double totalCapacity) {
        super(deviceName, totalCapacity);
    }

    @Override
    public void readData() {
        System.out.println("Reading data from SSD...");
        System.out.println("SSD Read Speed: 500 MB/s");
    }

    @Override
    public void writeData() {
        System.out.println("Writing data to SSD...");
        System.out.println("SSD Write Speed: 450 MB/s");
    }

    @Override
    public void displayStorageInfo() {
        System.out.println("\n--- SSD Information ---");
        super.displayStorageInfo();
        System.out.println("Storage Type: Solid State Drive");
    }
}
