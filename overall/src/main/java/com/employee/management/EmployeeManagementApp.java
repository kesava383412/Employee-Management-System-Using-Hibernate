package com.employee.management;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmployeeManagementApp {

    static Scanner sc = new Scanner(System.in);

    static SessionFactory sessionFactory =
            new Configuration().configure().buildSessionFactory();

    public static void main(String[] args) {

        System.out.println("===== WELCOME TO EMPLOYEE MANAGEMENT SYSTEM =====");

        while (true) {

            System.out.println("\nChoose an Option:");
            System.out.println("1 -> Add New Employee");
            System.out.println("2 -> Get Employee Details");
            System.out.println("3 -> Remove Employee");
            System.out.println("4 -> Update Employee Details");
            System.out.println("5 -> Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addEmployee();
                    break;

                case 2:
                    getEmployee();
                    break;

                case 3:
                    removeEmployee();
                    break;

                case 4:
                    updateEmployee();
                    break;

                case 5:
                    System.out.println("Thank You for Using Employee Management System.");
                    sessionFactory.close();
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice. Please Enter Between 1 to 5.");
            }
        }
    }

    // ADD EMPLOYEE
    public static void addEmployee() {

        Session session = sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();

        System.out.println("Enter Employee Name:");
        String name = sc.next();

        System.out.println("Enter Employee Age:");
        int age = sc.nextInt();

        System.out.println("Enter Employee Email:");
        String email = sc.next();

        Employee employee = new Employee(name, age, email);

        session.persist(employee);

        transaction.commit();

        session.close();

        System.out.println("Employee Added Successfully.");
    }

    // GET EMPLOYEE
    public static void getEmployee() {

        Session session = sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();

        System.out.println("Enter Employee ID:");

        int id = sc.nextInt();

        Employee employee = session.get(Employee.class, id);

        if (employee != null) {

            System.out.println(employee);

        } else {

            System.out.println("Employee Not Found.");
        }

        transaction.commit();

        session.close();
    }

    // REMOVE EMPLOYEE
    public static void removeEmployee() {

        Session session = sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();

        System.out.println("Enter Employee ID to Remove:");

        int id = sc.nextInt();

        Employee employee = session.get(Employee.class, id);

        if (employee != null) {

            session.remove(employee);

            System.out.println("Employee Removed Successfully.");

        } else {

            System.out.println("Employee Does Not Exist.");
        }

        transaction.commit();

        session.close();
    }

    // UPDATE EMPLOYEE
    public static void updateEmployee() {

        Session session = sessionFactory.openSession();

        Transaction transaction = session.beginTransaction();

        System.out.println("Enter Employee ID to Update:");

        int id = sc.nextInt();

        Employee employee = session.get(Employee.class, id);

        if (employee != null) {

            System.out.println("Enter Updated Name:");
            String name = sc.next();

            System.out.println("Enter Updated Age:");
            int age = sc.nextInt();

            System.out.println("Enter Updated Email:");
            String email = sc.next();

            employee.setName(name);
            employee.setAge(age);
            employee.setEmail(email);

            System.out.println("Employee Details Updated Successfully.");

        } else {

            System.out.println("Employee ID Not Found.");
        }

        transaction.commit();

        session.close();
    }
}