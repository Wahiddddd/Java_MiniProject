package ManajemenPerpustakaan2;

public class Student extends User {
    private String major;

    public Student(String name, String userId, String major) {
        super(name, userId);
        this.major = major;
    }

    @Override
    public int getMaxBooksAllowed() {
        return 3;
    }

    public String getMajor() {
        return major;
    }

    @Override
    public String toString() {
        return String.format("Student: %s, Major: %s, ID: %s, Borrowed: %d/%d",
                name, major, userId, borrowedBooks.size(), getMaxBooksAllowed());
    }
}