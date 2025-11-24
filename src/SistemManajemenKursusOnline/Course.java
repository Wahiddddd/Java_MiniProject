package SistemManajemenKursusOnline;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String title;
    private String instructor;
    private List<Student> students;

    public Course(String title, String instructor) {
        this.title = title;
        this.instructor = instructor;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student s) {
        if (s.isActive()) {
            students.add(s);
            System.out.println(s.getName() + " berhasil ditambahkan ke course " + title);
        } else {
            System.out.println("Gagal! " + s.getName() + " belum aktivasi akun.");
        }
    }

    public void removeStudent(Student s) {
        if (students.remove(s)) {
            System.out.println(s.getName() + " dihapus dari course " + title);
        } else {
            System.out.println(s.getName() + " tidak terdaftar di course " + title);
        }
    }

    public void printCourseDetail() {
        System.out.println("\n=== Detail Course: " + title + " ===");
        System.out.println("Instructor: " + instructor);
        System.out.println("Jumlah Student: " + students.size());
        System.out.println("Daftar Students:");
        for (Student s : students) {
            System.out.println("- " + s);
        }
    }

    public String getTitle() {
        return title;
    }

    public int getStudentCount() {
        return students.size();
    }
}

