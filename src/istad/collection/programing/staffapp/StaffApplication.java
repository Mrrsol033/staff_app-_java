package istad.collection.programing.staffapp;

import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StaffApplication {
    static void main() {
        Scanner input = new Scanner(System.in);

        // ✅ Shared list for all operations
        List<Staff> staffList = new ArrayList<>();
        staffList.add(new Staff("K-001", "Alex", "Male", "Software Engineer",BigDecimal.valueOf(500),  true));
        staffList.add(new Staff("K-002", "Bob", "Female","Web Developer",  BigDecimal.valueOf(700) ,true));
        staffList.add(new Staff("K-003", "Brown", "Male","IT Support", BigDecimal.valueOf(400),  false));

        System.out.println("===========[ STAFF MANAGEMENT SYSTEM ]============");

        while (true) {
            System.out.println("\n1. List Staff");
            System.out.println("2. Search Staff");
            System.out.println("3. Add New Staff");
            System.out.println("4. Update Staff");
            System.out.println("5. Delete Staff");
            System.out.println("0. Exit");
            System.out.print("-> Choose an option: ");
            int option = input.nextInt();
            input.nextLine();

            switch (option) {
                case 1 -> displayStaff(staffList);
                case 2 -> StaffSearch.searchMenu(staffList, input);
                case 3 -> StaffAdd.addStaff(staffList, input);
                case 4 -> StaffUpdate.updateStaff(staffList, input);
                case 5 -> StaffDelete.deleteStaff(staffList, input);
                case 0 -> {
                    System.out.println(" Goodbye!");
                    System.exit(0);
                }
                default -> System.out.println(" Invalid option!");
            }
        }
    }

    // Table view helper
    private static void displayStaff(List<Staff> staffList) {
        Table table = new Table(6, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell("ID");
        table.addCell("NAME");
        table.addCell("GENDER");
        table.addCell("POSITION");
        table.addCell("SALARY");
        table.addCell("STATUS");

        for (Staff s : staffList) {
            table.addCell(s.getId());
            table.addCell(s.getName());
            table.addCell(s.getGender());
            table.addCell(s.getPosition());
            table.addCell(s.getSalary().toString());
            table.addCell(s.getStatus() ? "Active" : "Inactive");
        }

        System.out.println(table.render());
        }
    }
