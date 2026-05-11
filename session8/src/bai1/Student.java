package bai1;

public class Student {
    private int id;
    private String name;
    private int age;

    public Student() {
    }

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    @Override
    public String toString() {
        return
                "Id=" + id +
                ", Name='" + name + '\'' +
                ", Age=" + age;
    }

    public static void main(String[] args) {
        Student student = new Student(1,"truong",19);
        System.out.println(student.toString());
    }
}
