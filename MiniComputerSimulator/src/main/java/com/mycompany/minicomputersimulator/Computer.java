

package com.mycompany.minicomputersimulator;

import java.util.ArrayList;

public class Computer {

    private String computerName;
    private CPU cpu;
    private RAM ram;
    private Storage storage;
    private boolean powerOn;

    private ArrayList<Connectable> devices;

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

        devices = new ArrayList<>();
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

    // Storage operations

    public void readStorageData() {
        storage.readData();
    }

    public void writeStorageData() {
        storage.writeData();
    }

   

    public void connectDevice(Connectable device) {

        if (device == null) {
            System.out.println("Invalid device!");
            return;
        }

        if (devices.contains(device)) {
            System.out.println("Device is already connected.");
            return;
        }

        devices.add(device);
        device.connect();
    }

    public void disconnectDevice(Connectable device) {

        if (device == null || !devices.contains(device)) {
            System.out.println("Device is not connected.");
            return;
        }

        device.disconnect();
        devices.remove(device);
    }

    public void displayConnectedDevices() {

        System.out.println("\n--- Connected Devices ---");

        if (devices.isEmpty()) {
            System.out.println("No devices connected.");
            return;
        }

        for (Connectable device : devices) {
            System.out.println(device.getDeviceName());
        }
    }

    

    public void replaceStorage(Storage newStorage) {

        if (powerOn) {
            System.out.println("Turn off the computer before replacing storage!");
            return;
        }

        if (newStorage == null) {
            System.out.println("Invalid storage device!");
            return;
        }

        storage = newStorage;
        System.out.println("Storage replaced successfully.");
    }

    public void replaceRAM(RAM newRam) {

        if (powerOn) {
            System.out.println("Turn off the computer before replacing RAM!");
            return;
        }

        if (newRam == null) {
            System.out.println("Invalid RAM!");
            return;
        }

        ram = newRam;
        System.out.println("RAM upgraded successfully.");
    }

    public void replaceCPU(CPU newCPU) {

        if (powerOn) {
            System.out.println("Turn off the computer before replacing CPU!");
            return;
        }

        if (newCPU == null) {
            System.out.println("Invalid CPU!");
            return;
        }

        cpu = newCPU;
        System.out.println("CPU replaced successfully.");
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
