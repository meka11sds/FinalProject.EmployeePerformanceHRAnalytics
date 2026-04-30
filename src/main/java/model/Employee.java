package model;

import java.util.ArrayList;
import java.util.List;

public class Employee extends Person {
    private Department department;
    private double salary;
    private List<Double> scores;

    public Employee(int id, String name, String email, Department department, double salary) {
        super(id, name, email);
        this.department = department;
        setSalary(salary); //вызов метода
        this.scores = new ArrayList<>();
    }

    public Department getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary <= 0) {
            throw new IllegalArgumentException("The salary cannot be negative");
        }
        this.salary = salary; //только если salary > 0
    }

    public void addScore(double score) {
        if (score >= 1 && score <= 10) {
            scores.add(score);
        }
    }

    public double getAveragePerformance() {
        if (scores.isEmpty()) return 0;
        double sum = 0;
        for (double s : scores) {
            sum += s;
        }
        return sum / scores.size();
    }

    @Override
    public String toString() {
        return "ID: " + getId() +
                " | Name: " + getName() +
                " | Email: " + getEmail() +
                " | Dept: " + (getDepartment() != null ? getDepartment() : "No Dept") +
                " | Salary: " + getSalary() +
                " | Avg Score: " + getAveragePerformance();
    }

}