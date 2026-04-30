package service;

import model.Employee;
import java.util.ArrayList;
import java.util.List;

public class HRService {
    private List<Employee> employees = new ArrayList<>();

    //добавить сотрудника
    public void add(Employee e) {
        employees.add(e);
    }

    //показать всех
    public void showAll() {
        for (Employee e: employees) {
            System.out.println(e);
        }
    }

    //средний балл
    public double averageScore() {
        double sum = 0;
        for (Employee e: employees) {
            sum += e.getAveragePerformance();
        }
        if (employees.isEmpty()) return 0;
        return sum / employees.size();
    }

    //топ
    public List<Employee> topEmployees() {
        List<Employee> top = new ArrayList<>();

        if (employees.isEmpty()) return top;
        double max = employees.get(0).getAveragePerformance();
        for (Employee e: employees) {
            if (e.getAveragePerformance() > max) {
                max = e.getAveragePerformance();
            }
        }

        for (Employee e: employees) {
            if (e.getAveragePerformance() == max) {
                top.add(e);
            }
        }
        return top;
    }

    public List<Employee> getAll() {
        return employees;
    }
}