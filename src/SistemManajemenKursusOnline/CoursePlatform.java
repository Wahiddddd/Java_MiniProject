package SistemManajemenKursusOnline;

import java.util.ArrayList;
import java.util.List;

public class CoursePlatform {
    private List<Course> courses = new ArrayList<>();

    public void addCourse(Course c) {
        courses.add(c);
        System.out.println("Course " + c.getTitle() + " berhasil ditambahkan ke platform.");
    }

    public void listAllCourses() {
        System.out.println("\n=== Semua Course di Platform ===");
        for (Course c : courses) {
            System.out.println(c.getTitle() + " (" + c.getStudentCount() + " students)");
        }
    }

    public Course findCourseByTitle(String title) {
        for (Course c : courses) {
            if (c.getTitle().equalsIgnoreCase(title)) {
                return c;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        CoursePlatform platform = new CoursePlatform();

        // 1. Buat 3 student
        Student s1 = new Student("Wahid", "wahid@mail.com");
        Student s2 = new Student("Siti", "siti@mail.com");
        Student s3 = new Student("Budi", "budi@mail.com");

        // 2. Aktivasi 2 student
        s1.activateAccount();
        s2.activateAccount();

        // 3. Buat 2 course
        Course c1 = new Course("Java Backend", "Mr. Andi");
        Course c2 = new Course("UI/UX Dasar", "Mrs. Dina");

        // 4. Tambah courses ke platform
        platform.addCourse(c1);
        platform.addCourse(c2);

        // 5. Tambah student ke course
        c1.addStudent(s1);
        c1.addStudent(s2);
        c1.addStudent(s3); // ini gagal karena Budi belum aktif

        // 6. Tampilkan detail course
        c1.printCourseDetail();
        c2.printCourseDetail();

        // 7. Nonaktifkan 1 student lalu remove dari course
        s2.deactivateAccount();
        c1.removeStudent(s2);

        // 8. Tampilkan semua course
        platform.listAllCourses();
    }
}

