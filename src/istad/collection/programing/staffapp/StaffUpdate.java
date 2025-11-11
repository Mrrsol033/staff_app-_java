package istad.collection.programing.staffapp;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class StaffUpdate {
    public static void updateStaff(List<Staff> staffList, Scanner input) {
        input.nextLine(); // Clear buffer if needed (important if nextInt() was used before)

        System.out.print("Enter ID: ");
        String id = input.nextLine();

        for (Staff staff : staffList) {
            if (staff.getId().equalsIgnoreCase(id)) {
                System.out.print("Enter new name (" + staff.getName() + "): ");
                String name = input.nextLine();
                if (!name.isEmpty()) staff.setName(name);

                System.out.print("Enter new gender (" + staff.getGender() + "): ");
                String gender = input.nextLine();
                if (!gender.isEmpty()) staff.setGender(gender);

                System.out.print("Enter new position (" + staff.getPosition() + "): ");
                String position = input.nextLine();
                if (!position.isEmpty()) staff.setPosition(position);

                System.out.print("Enter new salary (" + staff.getSalary() + "): ");
                String salaryStr = input.nextLine();
                if (!salaryStr.isEmpty()) staff.setSalary(new BigDecimal(salaryStr));

                System.out.print("Enter new status (" + staff.getStatus() + "): ");
                String statusStr = input.nextLine();
                if (!statusStr.isEmpty()) staff.setStatus(Boolean.parseBoolean(statusStr));

                System.out.println(" Staff updated successfully!");
                return;
            }
        }

        System.out.println(" Staff ID not found!");
    }
}
