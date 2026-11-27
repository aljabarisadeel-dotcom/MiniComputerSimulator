
package com.mycompany.minicomputersimulator;

import java.util.Scanner;

public class MiniComputerSimulator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

      
        CPU cpu = new CPU("Intel i5", 6, 3.5);
        RAM ram = new RAM(16);
        Storage storage = new Storage("Hard Disk", 500);

    
        Computer computer = new Computer(
            "My Computer", cpu, ram, storage
        );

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
                    ram.displayMemoryInfo();
                    break;

                case 5:
                    System.out.print("Enter amount of RAM to allocate: ");

                    if (!input.hasNextDouble()) {
                        System.out.println("Please enter a valid amount!");
                        input.next();
                        break;
                    }

                    double allocate = input.nextDouble();

                    if (ram.allocateMemory(allocate)) {
                        System.out.println("Memory allocated successfully.");
                    } else {
                        System.out.println("Memory allocation failed.");
                    }
                    break;

                case 6:
                    System.out.print("Enter amount of RAM to release: ");

                    if (!input.hasNextDouble()) {
                        System.out.println("Please enter a valid amount!");
                        input.next();
                        break;
                    }

                    double release = input.nextDouble();

                    if (ram.releaseMemory(release)) {
                        System.out.println("Memory released successfully.");
                    } else {
                        System.out.println("Memory release failed.");
                    }
                    break;

                case 7:
                    storage.displayStorageInfo();
                    break;

                case 8:
                    System.out.print("Enter amount of data to store: ");

                    if (!input.hasNextDouble()) {
                        System.out.println("Please enter a valid amount!");
                        input.next();
                        break;
                    }

                    double store = input.nextDouble();

                    if (storage.storeData(store)) {
                        System.out.println("Data stored successfully.");
                    } else {
                        System.out.println("Storage operation failed.");
                    }
                    break;

                case 9:
                    System.out.print("Enter amount of data to remove: ");

                    if (!input.hasNextDouble()) {
                        System.out.println("Please enter a valid amount!");
                        input.next();
                        break;
                    }

                    double remove = input.nextDouble();

                    if (storage.removeData(remove)) {
                        System.out.println("Data removed successfully.");
                    } else {
                        System.out.println("Remove operation failed.");
                    }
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

