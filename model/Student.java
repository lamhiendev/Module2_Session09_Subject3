package model;

public class Student {
    private String id;
    private String fullName;
    private int age;
    private double gpa;
    private static int count = 0;
    private final double MIN_GPA = 0.0;
    private final double MAX_GPA = 4.0;
    public Student(String id, String fullName, int age, double gpa) {
        this.id = id;
        this.fullName = fullName;
        this.age = age;
        this.gpa = gpa;
        count++;
    }
    public void printInfo(){
        System.out.println("ID: " + id);
        System.out.println("Full name: " + fullName);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
    }

    public static int getCount() {
        return count;
    }
}
