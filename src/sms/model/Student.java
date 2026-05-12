package sms.model;

public class Student {
    private static int nextId = 1001;

    private final String studentId;
    private String name;
    private int age;
    private String course;

    public Student(String name, int age, String course) {
        this.studentId = generateStudentId();
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public static synchronized String generateStudentId() {
        return "STU" + nextId++;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
