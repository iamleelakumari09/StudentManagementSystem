package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.util.Scanner;
import java.sql.PreparedStatement;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/practice_db";
        String user = "root";
        System.out.print("Enter MySQL passwoord: ");
        String password = sc.nextLine();

        try (Connection con = DriverManager.getConnection(url, user, password)) {

            System.out.println("Database connected successfully!");
            while (true) {
                System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                if (!sc.hasNextInt()) {
                    System.out.println("Invalid input! Please enter a number.");
                    sc.nextLine();
                    continue;
                }

                int choice = sc.nextInt();
                Statement stmt = con.createStatement();
                switch (choice) {
                    case 1:
                        System.out.print("Enter student ID: ");
                        if (!sc.hasNextInt()) {
                            System.out.println("Invalid ID! Please enter a number.");
                            sc.nextLine();
                            continue;
                        }

                        int id = sc.nextInt();
                        sc.nextLine();

                        if (id <= 0) {
                            System.out.println("Student ID must be positive!");
                            continue;
                        }

                        System.out.print("Enter student name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter student age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter student course: ");
                        String course = sc.nextLine();

                        String sql = "INSERT INTO students (id, name, age, course) VALUES (?, ?, ?, ?)";

                        try (PreparedStatement ps = con.prepareStatement(sql)) {
                            ps.setInt(1, id);
                            ps.setString(2, name);
                            ps.setInt(3, age);
                            ps.setString(4, course);


                            ps.executeUpdate();
                            System.out.println("Student added successfully!");

                        } catch (SQLException e) {
                            if (e.getErrorCode() == 1062) {
                                System.out.println("Student ID already exists!");
                            } else {
                                System.out.println("Database error: " + e.getMessage());
                            }
                        }
                        break;


                    case 2:
                        System.out.println("View Students");

                        ResultSet rs = stmt.executeQuery("SELECT * FROM students");

                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt("id"));
                            System.out.println("Name: " + rs.getString("name"));
                            System.out.println("Age: " + rs.getInt("age"));
                            System.out.println("Course: " + rs.getString("course"));
                        }
                        break;
                    case 3:
                        System.out.print("Enter student ID to update: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter new age: ");
                        int newAge = sc.nextInt();

                        String updateSql = "UPDATE students SET age = ? WHERE id = ?";

                        try (PreparedStatement ps = con.prepareStatement(updateSql)) {
                            ps.setInt(1, newAge);
                            ps.setInt(2, updateId);

                            int rows = ps.executeUpdate();

                            if (rows > 0) {
                                System.out.println("Student updated successfully!");
                            } else {
                                System.out.println("Student not found!");
                            }
                        }
                        break;

                    case 4:
                        System.out.print("Enter student ID to delete: ");
                        int deleteId = sc.nextInt();

                        String deleteSql = "DELETE FROM students WHERE id = ?";

                        try (PreparedStatement ps = con.prepareStatement(deleteSql)) {

                            ps.setInt(1, deleteId);

                            int rows = ps.executeUpdate();

                            if (rows > 0) {
                                System.out.println("Student deleted successfully!");
                            } else {
                                System.out.println("Student not found!");
                            }
                        }
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            } // Closing while loop

        } catch (SQLException e) {
            System.out.println("Connection failed!");
            e.printStackTrace();
        }
    }
}

