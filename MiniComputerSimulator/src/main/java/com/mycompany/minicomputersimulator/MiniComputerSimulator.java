
package com.mycompany.minicomputersimulator;

import java.util.Scanner;

public class MiniComputerSimulator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

      
        CPU cpu = new CPU("Intel i5", 6, 3.5);
        RAM ram = new RAM(16);
        Storage storage = new HDD("Hard Disk", 500);

        
        Computer computer = new Computer(
                "My Computer", cpu, ram, storage
        );

        
        Printer printer = new Printer("HP Printer");
        Keyboard keyboard = new Keyboard("Logitech Keyboard");

        int choice;

        do {

            System.out.println("\n========== Mini Computer Simulator ==========");
            System.out.println("1. Power On Computer");
            System.out.println("2. Shut Down Computer");
            System.out.println("3. Display Computer Specifications");
            System.out.println("4. Display RAM Information");
            System.out.println("5. Allocate RAM");
            System.out.println("6. Release RAM");
            System.out.println("7. Display Storage Information");
            System.out.println("8. Store Data");
            System.out.println("9. Remove Data");
            System.out.println("10. Read Storage Data");
            System.out.println("11. Write Storage Data");
            System.out.println("12. Connect Printer");
            System.out.println("13. Connect Keyboard");
            System.out.println("14. Disconnect Printer");
            System.out.println("15. Disconnect Keyboard");
            System.out.println("16. Display Connected Devices");
            System.out.println("17. Replace Storage with HDD");
            System.out.println("18. Replace Storage with SSD");
            System.out.println("19. Upgrade RAM");
            System.out.println("20. Replace CPU");
            System.out.println("0. Exit");

            System.out.print("Choose an option: ");

            if (!input.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                input.next();
                choice = -1;
                continue;
            }

            choice = input.nextInt();

            switch (choice) {

                case 1:
                    computer.powerOn();
                    break;

                case 2:
                    computer.shutDown();
                    break;

                case 3:
                    computer.displaySpecifications();
                    break;

                case 4:
                    computer.getRam().displayMemoryInfo();
                    break;

                case 5:
                    System.out.print("Enter amount of RAM to allocate: ");

                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid amount!");
                        input.next();
                        break;
                    }

                    double allocate = input.nextDouble();

                    if (computer.getRam().allocateMemory(allocate)) {
                        System.out.println("Memory allocated successfully.");
                    } else {
                        System.out.println("Memory allocation failed.");
                    }
                    break;

                case 6:
                    System.out.print("Enter amount of RAM to release: ");

                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid amount!");
                        input.next();
                        break;
                    }

                    double release = input.nextDouble();

                    if (computer.getRam().releaseMemory(release)) {
                        System.out.println("Memory released successfully.");
                    } else {
                        System.out.println("Memory release failed.");
                    }
                    break;

                case 7:
                    computer.getStorage().displayStorageInfo();
                    break;

                case 8:
                    System.out.print("Enter amount of data to store: ");

                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid amount!");
                        input.next();
                        break;
                    }

                    double store = input.nextDouble();

                    if (computer.getStorage().storeData(store)) {
                        System.out.println("Data stored successfully.");
                    } else {
                        System.out.println("Storage operation failed.");
                    }
                    break;

                case 9:
                    System.out.print("Enter amount of data to remove: ");

                    if (!input.hasNextDouble()) {
                        System.out.println("Invalid amount!");
                        input.next();
                        break;
                    }

                    double remove = input.nextDouble();

                    if (computer.getStorage().removeData(remove)) {
                        System.out.println("Data removed successfully.");
                    } else {
                        System.out.println("Remove operation failed.");
                    }
                    break;

                case 10:
                    computer.readStorageData();
                    break;

                case 11:
                    computer.writeStorageData();
                    break;

                case 12:
                    computer.connectDevice(printer);
                    break;

                case 13:
                    computer.connectDevice(keyboard);
                    break;

                case 14:
                    computer.disconnectDevice(printer);
                    break;

                case 15:
                    computer.disconnectDevice(keyboard);
                    break;

                case 16:
                    computer.displayConnectedDevices();
                    break;

                case 17:
                    computer.replaceStorage(
                            new HDD("New Hard Disk", 500)
                    );
                    break;

                case 18:
                    computer.replaceStorage(
                            new SSD("New SSD", 1000)
                    );
                    break;

                case 19:
                    computer.replaceRAM(new RAM(32));
                    break;

                case 20:
                    computer.replaceCPU(
                            new CPU("Intel i7", 8, 4.0)
                    );
                    break;

                case 0:
                    System.out.println("Exiting the program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 0);

        input.close();
    }
}
