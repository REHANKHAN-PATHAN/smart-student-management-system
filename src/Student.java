public class Student {

    private int id;

    private String name;

    private String course;

    private String email;

    private int marks;

    private int attendance;

    public Student(
            int id,
            String name,
            String course,
            String email,
            int marks,
            int attendance
    ) {

        this.id = id;

        this.name = name;

        this.course = course;

        this.email = email;

        this.marks = marks;

        this.attendance = attendance;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public String getEmail() {
        return email;
    }

    public int getMarks() {
        return marks;
    }

    public int getAttendance() {
        return attendance;
    }
}