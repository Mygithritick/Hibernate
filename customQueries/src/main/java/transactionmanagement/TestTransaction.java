package transactionmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class TestTransaction {
    public static void main(String args[]) {
        String url = "jdbc:postgresql://localhost:5432/college";
        String user = "postgres";
        String password = "hritick123";

        Scanner s = new Scanner(System.in);

        try (Connection c = DriverManager.getConnection(url, user, password)) {
            // Step 1: Disable auto-commit for transaction management
            c.setAutoCommit(false);

            String sql = "INSERT INTO students(id, name, email) VALUES (?, ?, ?)";
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                for (int i = 0; i < 2; i++) {
                    insertData(ps, s);  // set data
                    ps.executeUpdate(); // execute insert
                }

                // Step 2: Commit the transaction
                c.commit();
                System.out.println("Transaction committed successfully.");
            } catch (Exception e) {
                c.rollback(); // Step 3: Rollback in case of error
                System.out.println("Transaction rolled back due to error.");
                e.printStackTrace();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            s.close(); // Close scanner
        }
    }

    public static void insertData(PreparedStatement p, Scanner s) throws Exception {
        System.out.print("Enter ID: ");
        p.setInt(1, s.nextInt());
        s.nextLine(); // consume leftover newline

        System.out.print("Enter Name: ");
        p.setString(2, s.nextLine());

        System.out.print("Enter Email: ");
        p.setString(3, s.nextLine());
    }
}
