package istad.collection.programing.staffapp;

import org.nocrala.tools.texttablefmt.*;
import java.util.*;

public class StaffSearch {

    public static void searchMenu(List<Staff> staffList, Scanner sc) {
        System.out.print(" Enter ID or Name to search: ");
        String search = sc.nextLine();

        List<Staff> results = new ArrayList<>();
        for (Staff staff : staffList) {
            if (staff.getId().equalsIgnoreCase(search) ||
                    staff.getName().toLowerCase().contains(search.toLowerCase())) {
                results.add(staff);
            }
        }

        if (results.isEmpty()) {
            System.out.println(" No staff found.");
            return;
        }

        Table table = new Table(6, BorderStyle.UNICODE_ROUND_BOX_WIDE);
        table.addCell("ID");
        table.addCell("NAME");
        table.addCell("GENDER");
        table.addCell("POSITION");
        table.addCell("SALARY");
        table.addCell("STATUS");

        for (Staff s : results) {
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
