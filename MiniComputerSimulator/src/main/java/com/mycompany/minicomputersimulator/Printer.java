
package com.mycompany.minicomputersimulator;

public class Printer implements Connectable {

    private String deviceName;
    private boolean connected;

    public Printer(String deviceName) {
        this.deviceName = deviceName;
        this.connected = false;
    }

    @Override
    public void connect() {
        connected = true;
        System.out.println(deviceName + " connected.");
    }

    @Override
    public void disconnect() {
        connected = false;
        System.out.println(deviceName + " disconnected.");
    }

    @Override
    public String getDeviceName() {
        return deviceName;
    }
}

