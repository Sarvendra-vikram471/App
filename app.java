import java.sql.*;
import java.util.Scanner;

public class app {

    static final String URL = "jdbc:mysql://mysql:3306/companydb";
    static final String USER = "root";
    static final String PASSWORD = "eren@123";

    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement stmt = conn.createStatement();

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS employees (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "name VARCHAR(100)," +
                "salary DOUBLE)"
            );

            Scanner sc = new Scanner(System.in);

            while (true) {
                System.out.println("\n=== Employee Manager ===");
                System.out.println("1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Exit");
                System.out.print("Choose: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();

                        PreparedStatement ps = conn.prepareStatement(
                            "INSERT INTO employees(name,salary) VALUES (?,?)"
                        );
                        ps.setString(1, name);
                        ps.setDouble(2, salary);
                        ps.executeUpdate();

                        System.out.println("Employee Added!");
                        break;

                    case 2:
                        ResultSet rs = stmt.executeQuery("SELECT * FROM employees");

                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getDouble("salary")
                            );
                        }
                        break;

                    case 3:
                        conn.close();
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}