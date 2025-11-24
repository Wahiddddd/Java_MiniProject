package ManajemenPerpustakaan2;

public class Book {
    private String id;
    private String title;
    private String author;
    private Category category;
    private boolean isBorrowed;

    //constructor
    public Book(String id, String title, String author, Category category) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isBorrowed = false;
    }

    // TODO: Buat getter/setter
    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public boolean borrowBook() {
        if (isBorrowed) return false;
        isBorrowed = true;
        return true;
    }

    public boolean returnBook() {
        if (!isBorrowed) return false;
        isBorrowed = false;
        return true;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + title + " - " + author + " (" + category + ")";
    }
}

