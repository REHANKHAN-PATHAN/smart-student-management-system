import java.sql.*;
import java.util.Scanner;

public class StudentDAO {

    Connection con =
    DBConnection.getConnection();

    Scanner sc = new Scanner(System.in);

    // ADD STUDENT

    public void addStudent() {

        try {

            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            System.out.print("Enter Attendance: ");
            int attendance = sc.nextInt();

            String query =
            "INSERT INTO students(name, course, email, marks, attendance) VALUES(?,?,?,?,?)";

            PreparedStatement pst =
            con.prepareStatement(query);

            pst.setString(1, name);
            pst.setString(2, course);
            pst.setString(3, email);
            pst.setInt(4, marks);
            pst.setInt(5, attendance);

            pst.executeUpdate();

            System.out.println(
                    "Student Added Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // VIEW STUDENTS

    public void viewStudents() {

        try {

            String query =
            "SELECT * FROM students";

            Statement st =
            con.createStatement();

            ResultSet rs =
            st.executeQuery(query);

            System.out.println(
                    "\n===== ALL STUDENTS ====="
            );

            while (rs.next()) {

                System.out.println(

                        rs.getInt("id") + " | " +

                        rs.getString("name") + " | " +

                        rs.getString("course") + " | " +

                        rs.getString("email") + " | " +

                        rs.getInt("marks") + " | Attendance: " +

                        rs.getInt("attendance") + "%"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // SEARCH STUDENT

    public void searchStudent() {

        try {

            System.out.print(
                    "Enter Student ID: "
            );

            int id = sc.nextInt();

            String query =
            "SELECT * FROM students WHERE id=?";

            PreparedStatement pst =
            con.prepareStatement(query);

            pst.setInt(1, id);

            ResultSet rs =
            pst.executeQuery();

            if (rs.next()) {

                System.out.println(

                        rs.getInt("id") + " | " +

                        rs.getString("name") + " | " +

                        rs.getString("course") + " | " +

                        rs.getString("email") + " | " +

                        rs.getInt("marks") + " | Attendance: " +

                        rs.getInt("attendance") + "%"
                );
            }

            else {

                System.out.println(
                        "Student Not Found"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // UPDATE STUDENT

    public void updateStudent() {

        try {

            sc.nextLine();

            System.out.print(
                    "Enter Student ID To Update: "
            );

            int id =
            Integer.parseInt(sc.nextLine());

            System.out.print(
                    "Enter New Name: "
            );

            String name =
            sc.nextLine();

            System.out.print(
                    "Enter New Course: "
            );

            String course =
            sc.nextLine();

            System.out.print(
                    "Enter New Email: "
            );

            String email =
            sc.nextLine();

            System.out.print(
                    "Enter New Marks: "
            );

            int marks =
            Integer.parseInt(sc.nextLine());

            System.out.print(
                    "Enter New Attendance: "
            );

            int attendance =
            Integer.parseInt(sc.nextLine());

            String query =
            "UPDATE students SET name=?, course=?, email=?, marks=?, attendance=? WHERE id=?";

            PreparedStatement pst =
            con.prepareStatement(query);

            pst.setString(1, name);

            pst.setString(2, course);

            pst.setString(3, email);

            pst.setInt(4, marks);

            pst.setInt(5, attendance);

            pst.setInt(6, id);

            int rows =
            pst.executeUpdate();

            if (rows > 0) {

                System.out.println(
                        "Student Updated Successfully"
                );
            }

            else {

                System.out.println(
                        "Student Not Found"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // DELETE STUDENT

    public void deleteStudent() {

        try {

            System.out.print(
                    "Enter Student ID To Delete: "
            );

            int id = sc.nextInt();

            String query =
            "DELETE FROM students WHERE id=?";

            PreparedStatement pst =
            con.prepareStatement(query);

            pst.setInt(1, id);

            pst.executeUpdate();

            System.out.println(
                    "Student Deleted Successfully"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // SHOW TOPPER

    public void showTopper() {

        try {

            String query =
            "SELECT * FROM students ORDER BY marks DESC LIMIT 1";

            Statement st =
            con.createStatement();

            ResultSet rs =
            st.executeQuery(query);

            if (rs.next()) {

                System.out.println(
                        "\n===== TOPPER STUDENT ====="
                );

                System.out.println(

                        rs.getString("name") +

                        " | Marks: " +

                        rs.getInt("marks")
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // LOW ATTENDANCE STUDENTS

    public void lowAttendanceStudents() {

        try {

            String query =
            "SELECT * FROM students WHERE attendance < 75";

            Statement st =
            con.createStatement();

            ResultSet rs =
            st.executeQuery(query);

            System.out.println(
                    "\n===== LOW ATTENDANCE STUDENTS ====="
            );

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println(

                        rs.getInt("id") + " | " +

                        rs.getString("name") +

                        " | Attendance: " +

                        rs.getInt("attendance") + "%"
                );
            }

            if (!found) {

                System.out.println(
                        "No Students Found"
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}