
package com.mycompany.minicomputersimulator;
public class Computer {

    private String computerName;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean powerOn;


    public Computer(String computerName, CPU cpu, RAM ram, Storage storage) {

    if (computerName == null || computerName.trim().isEmpty()) {
        throw new IllegalArgumentException("Invalid computer name!");
    }

    if (cpu == null || ram == null || storage == null) {
        throw new IllegalArgumentException("Hardware components cannot be null!");
    }

    this.computerName = computerName;
    this.cpu = cpu;
    this.ram = ram;
    this.storage = storage;
    this.powerOn = false;
}

    public void powerOn() {

        if (!powerOn) {
            powerOn = true;
            System.out.println("Computer is now ON.");
        } else {
            System.out.println("Computer is already ON.");
        }
    }


    public void shutDown() {

        if (powerOn) {
            powerOn = false;
            cpu.resetRegisters();
            System.out.println("Computer is now OFF.");
        } else {
            System.out.println("Computer is already OFF.");
        }
    }


    public void displaySpecifications() {

        System.out.println("\n===== Computer Information =====");
        System.out.println("Computer Name: " + computerName);

        System.out.println("\n--- CPU Information ---");
        cpu.displaySpecifications();

        System.out.println("\n--- RAM Information ---");
        ram.displayMemoryInfo();

        System.out.println("\n--- Storage Information ---");
        storage.displayStorageInfo();

        displayPowerStatus();
    }


    public void displayPowerStatus() {

        if (powerOn) {
            System.out.println("Power Status: ON");
        } else {
            System.out.println("Power Status: OFF");
        }
    }


    public String getComputerName() {
        return computerName;
    }

    public CPU getCpu() {
        return cpu;
    }

    public RAM getRam() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public boolean isPowerOn() {
        return powerOn;
    }
}
