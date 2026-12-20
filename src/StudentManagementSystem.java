
import java.sql.*;
import java.util.Scanner;

public class StudentManagementSystem {

    static final String URL =
            "jdbc:mysql://localhost:3306/student_db";
    static final String USER = "root";
    static final String PASSWORD = "YOUR_ACTUAL_MYSQL_PASSWORD";

    static Scanner sc = new Scanner(System.in);

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // 1. Add Student
    public static void addStudent() {
        String sql = "INSERT INTO students (name, age, department) VALUES (?, ?, ?)";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, department);

            ps.executeUpdate();
            System.out.println("Student Added Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 2. View Students
    public static void viewStudents() {
        String sql = "SELECT * FROM students";

        try (Connection con = connect();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nID | NAME | AGE | DEPARTMENT");
            System.out.println("--------------------------------");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getInt("age") + " | " +
                                rs.getString("department")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 3. Update Student
    public static void updateStudent() {
        String sql = "UPDATE students SET name=?, age=?, department=? WHERE id=?";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Student ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter New Name: ");
            String name = sc.nextLine();

            System.out.print("Enter New Age: ");
            int age = Integer.parseInt(sc.nextLine());

            System.out.print("Enter New Department: ");
            String department = sc.nextLine();

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, department);
            ps.setInt(4, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully!");
            } else {
                System.out.println("Student ID Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 4. Delete Student
    public static void deleteStudent() {
        String sql = "DELETE FROM students WHERE id=?";

        try (Connection con = connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            System.out.print("Enter Student ID to Delete: ");
            int id = Integer.parseInt(sc.nextLine());

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully!");
            } else {
                System.out.println("Student ID Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Main Menu
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.println("================================");

            System.out.print("Enter Your Choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    addStudent();
                    break;

                case "2":
                    viewStudents();
                    break;

                case "3":
                    updateStudent();
                    break;

                case "4":
                    deleteStudent();
                    break;

                case "5":
                    System.out.println("Thank You for Using Student Management System!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }
        }
    }
}
