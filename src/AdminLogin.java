import java.sql.*;
import java.util.Scanner;

public class AdminLogin {

    public static boolean login() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con =
            DBConnection.getConnection();

            System.out.print("Enter Username: ");

            String username = sc.nextLine();

            System.out.print("Enter Password: ");

            String password = sc.nextLine();

            String query =
            "SELECT * FROM admin WHERE username=? AND password=?";

            PreparedStatement pst =
            con.prepareStatement(query);

            pst.setString(1, username);

            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "Login Successful"
                );

                return true;
            }

            else {

                System.out.println(
                        "Invalid Credentials"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}