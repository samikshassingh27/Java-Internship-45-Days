
package com.internship.day2.task1;
import com.internship.day2.task1.model.Student;
import com.internship.day2.task1.service.StudentService;

public class Main {
    public static void main(String[] args) {
        StudentService service = new StudentService();
        System.out.println("STUDENT MANAGEMENT SYSTEM");
        try {
            System.out.println("\n1. ADDING STUDENTS");
            service.addStudent(
                    new Student(101, "Samiksha", "samiksha@gmail.com", 95.5)
            );
            service.addStudent(
                    new Student(102, "Rahul", "rahul@gmail.com", 87.0)
            );
            service.addStudent(
                    new Student(103, "Aarav", "aarav@gmail.com", 91.5)
            );
            System.out.println("\n2. ALL STUDENTS");
            for (Student student : service.getAllStudents()) {
                System.out.println(student);
            }
            System.out.println("\n3. SEARCH STUDENT");
            Student found = service.getStudent(101);
            System.out.println(found);
            System.out.println("\n4. STUDENTS SORTED BY NAME");
            for (Student student : service.getSortedStudents()) {
                System.out.println(student);
            }
            System.out.println("\n5. UPDATE STUDENT");
            service.updateStudent(
                    new Student(102, "Rahul Sharma",
                            "rahul@gmail.com", 90.0)
            );
            System.out.println(service.getStudent(102));
            System.out.println("\n6. DELETE STUDENT");
            service.deleteStudent(103);
            System.out.println("\n7. REMAINING STUDENTS");
            for (Student student : service.getAllStudents()) {
                System.out.println(student);
            }
            System.out.println("\n8. VALIDATION TEST");
            service.addStudent(
                    new Student(104, "", "invalid-email", 110)
            );
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("APPLICATION FINISHED");
    }
}