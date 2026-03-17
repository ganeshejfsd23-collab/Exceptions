package com.company.Filehandling;

import java.io.*;
import java.util.Scanner;

public class EmployeeFileHandling {
    private static final String FILE_PATH = "employees.txt";

    // Create file if not exists
    public static void createFile() {
        try {
            File file = new File(FILE_PATH);
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getAbsolutePath());
            } else {
                System.out.println("File already exists at: " + file.getAbsolutePath());
            }
        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }
    }

    // Write employee details to file
    public static void addEmployee(String empId, String name, String department) {
        try (FileWriter fw = new FileWriter(FILE_PATH, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(empId + "," + name + "," + department);
            System.out.println("Employee added successfully!");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // Read employee details from file
    public static void readEmployees() {
        try (Scanner sc = new Scanner(new File(FILE_PATH))) {
            System.out.println("Employee Records:");
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");
                System.out.println("ID: " + data[0] + ", Name: " + data[1] + ", Dept: " + data[2]);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }

    // Delete file
    public static void deleteFile() {
        File file = new File(FILE_PATH);
        if (file.delete()) {
            System.out.println("File deleted successfully.");
        } else {
            System.out.println("Failed to delete file.");
        }
    }

    public static void main(String[] args) {
        createFile();  // Step 1: Create file

        // Step 2: Add employees
        addEmployee("101", "Alice", "HR");
        addEmployee("102", "Bob", "IT");
        addEmployee("103", "Charlie", "Finance");

        // Step 3: Read employees
        readEmployees();

        // Step 4: Delete file (optional)
        // deleteFile();
    }
}
