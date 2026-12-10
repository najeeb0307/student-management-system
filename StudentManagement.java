import java.sql.*;
import java.util.Scanner;

public class StudentManagement {
    // Change the password to your MySQL password
    static final String URL = "jdbc:mysql://localhost:3307/college";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            while (true) {
                System.out.println("\n===== Student Management System =====");
                System.out.println("1. Add student");
                System.out.println("2. View all students");
                System.out.println("3. Search student");
                System.out.println("4. Update student");
                System.out.println("5. Delete student");
                System.out.println("6. Exit");
                int choice = readInt("Enter choice: ");

                try {
                    switch (choice) {
                        case 1: addStudent(con); break;
                        case 2: viewStudents(con); break;
                        case 3: searchStudent(con); break;
                        case 4: updateStudent(con); break;
                        case 5: deleteStudent(con); break;
                        case 6: System.out.println("Bye!"); return;
                        default: System.out.println("Invalid choice");
                    }
                } catch (SQLException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not connect to database: " + e.getMessage());
        }
    }

    static String readText(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    // Keeps asking until the user types a number
    static int readInt(String message) {
        while (true) {
            try {
                return Integer.parseInt(readText(message));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    static void addStudent(Connection con) throws SQLException {
        String sql = "INSERT INTO students (id, name, department, marks) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, readInt("ID: "));
            ps.setString(2, readText("Name: "));
            ps.setString(3, readText("Department: "));
            ps.setInt(4, readInt("Marks: "));
            ps.executeUpdate();
            System.out.println("Student added.");
        }
    }

    static void viewStudents(Connection con) throws SQLException {
        String sql = "SELECT * FROM students ORDER BY id";
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            printRows(rs);
        }
    }

    static void searchStudent(Connection con) throws SQLException {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, readInt("ID to search: "));
            try (ResultSet rs = ps.executeQuery()) {
                printRows(rs);
            }
        }
    }

    static void updateStudent(Connection con) throws SQLException {
        String sql = "UPDATE students SET name = ?, department = ?, marks = ? WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(4, readInt("ID to update: "));
            ps.setString(1, readText("New name: "));
            ps.setString(2, readText("New department: "));
            ps.setInt(3, readInt("New marks: "));
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Student updated." : "Student not found.");
        }
    }

    static void deleteStudent(Connection con) throws SQLException {
        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, readInt("ID to delete: "));
            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ? "Student deleted." : "Student not found.");
        }
    }

    static void printRows(ResultSet rs) throws SQLException {
        boolean found = false;
        System.out.printf("%-6s %-20s %-12s %s%n", "ID", "Name", "Department", "Marks");
        while (rs.next()) {
            found = true;
            System.out.printf("%-6d %-20s %-12s %d%n",
                    rs.getInt("id"), rs.getString("name"),
                    rs.getString("department"), rs.getInt("marks"));
        }
        if (!found) System.out.println("No records found.");
    }
}