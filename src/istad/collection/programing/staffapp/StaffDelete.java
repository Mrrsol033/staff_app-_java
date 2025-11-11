package istad.collection.programing.staffapp;

import java.util.List;
import java.util.Scanner;

public class StaffDelete {
    public static void deleteStaff(List<Staff> staffList, Scanner input) {
        System.out.print("Enter staff ID to delete: ");
        String id = input.nextLine();

        for(int i = 0 ; i < staffList.size(); i++) {
            if(staffList.get(i).getId().equalsIgnoreCase(id)) {
                staffList.remove(i);
                System.out.println(" Staff deleted successfully!");
                return;
            }
        }
        System.out.println(" Staff ID not found!");
    }
}
