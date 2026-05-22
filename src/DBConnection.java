import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            String url =
            "jdbc:mysql://localhost:3306/studentdb";

            String user = "root";

            String password = "TKRKPATHAN";

            con = DriverManager.getConnection(
                    url,
                    user,
                    password
            );

            System.out.println(
                    "Database Connected Successfully"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}