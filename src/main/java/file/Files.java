package file;

import model.*;
import java.io.*;
import java.util.List;

public class Files {
    public static void save(List<Employee> employees) {
        try (PrintWriter writer = new PrintWriter("employees.txt")) {
            for (Employee e : employees) {
                writer.println(e.getId() + "," + e.getName() + "," + e.getEmail()
                                + "," + e.getDepartment() + ","
                                + e.getSalary() + "," + e.getAveragePerformance());
            }

        } catch (Exception e) {
            System.out.println("Error saving file");
        }
    }
}