package istad.collection.programing.staffapp;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class StaffAdd {
    public static void addStaff(List<Staff> staffList, Scanner input) {
        System.out.println("+++++++++[ Add new Staff ]+++++++++");
        input.nextLine();
        System.out.print("Enter ID: ");
        String id = input.nextLine();
        System.out.print("Enter Name: ");
        String name = input.nextLine();
        System.out.print("Enter Gender: ");
        String gender = input.nextLine();
        System.out.print("Enter Position: ");
        String position = input.nextLine();
        System.out.print("Enter Salary: ");
        BigDecimal salary = input.nextBigDecimal();
        System.out.print("Enter Status (true/false): ");
        boolean status = input.nextBoolean();

        staffList.add(new Staff(id, name, gender, position, salary, status));
        System.out.println("Staff added successfully!");
    }
}
