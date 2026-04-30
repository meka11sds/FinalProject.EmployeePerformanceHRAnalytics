package main;

import model.*;
import service.HRService;
import file.Files;
import exception.InvalidScoreException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HRService service = new HRService();

        while (true) {
            System.out.println("--- MENU ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Show All Employees");
            System.out.println("3. Add Score to Employee");
            System.out.println("4. Average Performance");
            System.out.println("5. Top Employees");
            System.out.println("6. Save to File");
            System.out.println("7. Exit");

            int choice;
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Enter a number!");
                sc.nextLine();
                continue;
            }

            try {
                switch (choice) {
                    case 1: {
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Department (IT, HR, SALES, FINANCE, MARKETING): ");
                        Department dep = Department.valueOf(sc.nextLine());

                        System.out.print("Salary: ");
                        double salary = sc.nextDouble();

                        Employee e = new Employee(id, name, email, dep, salary);
                        service.add(e);

                        System.out.println("Employee added!");
                        break;
                    }

                    case 2:
                        service.showAll();
                        break;

                    case 3: {
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();
                        Employee emp = null;
                        for (Employee e : service.getAll()) {
                            if (e.getId() == id) {
                                emp = e;
                                break;
                            }
                        }

                        if (emp == null) {
                            System.out.println("Employee not found!");
                            break;
                        }

                        System.out.print("Enter score (0-10): ");
                        double score = sc.nextDouble();
                        if (score < 0 || score > 10) {
                            throw new InvalidScoreException("Score must be 0-10");
                        }
                        emp.addScore(score);
                        System.out.println("Score added!");
                        break;
                    }

                    case 4:
                        System.out.println("Average: " + service.averageScore());
                        break;

                    case 5:
                        for (Employee e : service.topEmployees()) {
                            System.out.println(e);
                        }
                        break;

                    case 6:
                        Files.save(service.getAll());
                        System.out.println("Saved!");
                        break;

                    case 7:
                        System.out.println("Bye!");
                        return;

                    default:
                        System.out.println("Invalid option!");
                }

            } catch (InvalidScoreException e) {
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
                //из setSalary()!
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Input error!");
                sc.nextLine(); //очищает ввод
            }
        }
    }
}