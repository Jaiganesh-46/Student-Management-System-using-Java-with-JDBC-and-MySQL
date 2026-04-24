import java.sql.*;
import java.util.Scanner;

public class StudentManagementSystem {

    static final String URL = "jdbc:mysql://localhost:3306/studentdb";
    static final String USER = "root";
    static final String PASSWORD = "your_password";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addStudent(sc);
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent(sc);
                    break;

                case 4:
                    updateMarks(sc);
                    break;

                case 5:
                    deleteStudent(sc);
                    break;

                case 6:
                    System.out.println("Program Ended.");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    public static Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void addStudent(Scanner sc) {
        try {
            Connection con = getConnection();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Student Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Student Marks: ");
            double marks = sc.nextDouble();

            String query = "insert into students values (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, dept);
            ps.setDouble(4, marks);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Added Successfully.");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void viewStudents() {
        try {
            Connection con = getConnection();

            String query = "select * from students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n--- Student Records ---");

            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + " | " +
                        rs.getString(2) + " | " +
                        rs.getString(3) + " | " +
                        rs.getDouble(4)
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void searchStudent(Scanner sc) {
        try {
            Connection con = getConnection();

            System.out.print("Enter Student ID to Search: ");
            int id = sc.nextInt();

            String query = "select * from students where id = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Student Found:");
                System.out.println(
                        rs.getInt(1) + " | " +
                        rs.getString(2) + " | " +
                        rs.getString(3) + " | " +
                        rs.getDouble(4)
                );
            } else {
                System.out.println("Student Not Found.");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void updateMarks(Scanner sc) {
        try {
            Connection con = getConnection();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Marks: ");
            double marks = sc.nextDouble();

            String query = "update students set marks = ? where id = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setDouble(1, marks);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Marks Updated Successfully.");
            } else {
                System.out.println("Student Not Found.");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void deleteStudent(Scanner sc) {
        try {
            Connection con = getConnection();

            System.out.print("Enter Student ID to Delete: ");
            int id = sc.nextInt();

            String query = "delete from students where id = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully.");
            } else {
                System.out.println("Student Not Found.");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
