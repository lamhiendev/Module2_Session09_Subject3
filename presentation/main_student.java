package presentation;

import model.Student;



public class main_student {
    static void main() {
        Student student1 = new Student("001","Hien",21,3.3);
        Student student2 = new Student("002","Hop",22,4.0);
        Student student3 = new Student("003","Vinh",23,2.3);
        Student[] students = {student1,student2,student3};
        for (Student student : students) {
            student.printInfo();
        }
        System.out.println(Student.getCount());

    }
}
