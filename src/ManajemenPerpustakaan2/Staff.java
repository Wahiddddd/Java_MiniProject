package ManajemenPerpustakaan2;

public class Staff extends User {
    private String department;

    public Staff(String name, String userId, String department) {
        super(name, userId);
        this.department = department;
    }

    @Override
    public int getMaxBooksAllowed() {
        return 5;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return String.format("Staff: %s, Dept: %s, ID: %s, Borrowed: %d/%d",
                name, department, userId, borrowedBooks.size(), getMaxBooksAllowed());
    }
}
