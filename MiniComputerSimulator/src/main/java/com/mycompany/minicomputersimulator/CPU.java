
package com.mycompany.minicomputersimulator;
public class CPU {

    private String model;
    private int cores;
    private double clockSpeed;
    private double accumulator;
    private int programCounter;


public CPU(String model, int cores, double clockSpeed) {
    if (model == null || model.trim().isEmpty()) {
        throw new IllegalArgumentException("Invalid CPU model!");
    }

    if (cores <= 0) {
        throw new IllegalArgumentException("Number of cores must be positive!");
    }

    if (clockSpeed <= 0) {
        throw new IllegalArgumentException("Clock speed must be positive!");
    }

    this.model = model;
    this.cores = cores;
    this.clockSpeed = clockSpeed;
    this.accumulator = 0;
    this.programCounter = 0;
}

    public void displaySpecifications() {
        System.out.println("CPU Model: " + model);
        System.out.println("Number of Cores: " + cores);
        System.out.println("Clock Speed: " + clockSpeed + " GHz");
        System.out.println("Accumulator: " + accumulator);
        System.out.println("Program Counter: " + programCounter);
    }


    public void resetRegisters() {
        accumulator = 0;
        programCounter = 0;
    }

 
    public String getModel() {
        return model;
    }

    public int getCores() {
        return cores;
    }

    public double getClockSpeed() {
        return clockSpeed;
    }

    public double getAccumulator() {
        return accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }
}
