// Book.java - Kelas untuk merepresentasikan buku
public class Book {
    // Variabel instance - setiap objek Book memiliki nilai yang berbeda
    private String title;
    private String author;
    private double price;
    private boolean isAvailable;
    private int yearPublished;

    // Variabel static - dibagi oleh semua objek Book
    private static int totalBooks = 0;
    private static final double LATE_FEE_RATE = 0.1; // Konstanta untuk denda keterlambatan

    // Constructor dengan parameter - menunjukkan penggunaan tipe data
    public Book(String title, String author, double price, int yearPublished) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.yearPublished = yearPublished;
        this.isAvailable = true; // Default buku tersedia
        totalBooks++; // Increment variabel static
    }

    // Metode dengan parameter dan nilai balik - menunjukkan operator matematika dan casting
    public double calculateLateFee(int daysLate) {
        // Explicit casting dari int ke double
        double baseFee = (double) daysLate * LATE_FEE_RATE;

        // Operator matematika
        double finalFee = baseFee * price * 0.01;

        return finalFee;
    }

    // Metode tanpa parameter dengan nilai balik
    public boolean isOldBook() {
        // Menunjukkan pernyataan IF dan perbandingan boolean
        int currentYear = 2024;
        if (currentYear - yearPublished > 10) {
            return true;
        } else {
            return false;
        }
    }

    // Metode untuk meminjam buku - menunjukkan lingkup variabel
    public String borrowBook() {
        // Variabel lokal - hanya ada di dalam metode ini
        String message;
        boolean canBorrow = this.isAvailable; // Menggunakan variabel instance

        if (canBorrow) {
            this.isAvailable = false;
            message = "Buku '" + title + "' berhasil dipinjam";
        } else {
            message = "Buku '" + title + "' sedang tidak tersedia";
        }

        return message;
    }

    // Metode untuk mengembalikan buku
    public void returnBook() {
        this.isAvailable = true;
    }

    // Metode static - dapat dipanggil tanpa membuat objek
    public static int getTotalBooks() {
        return totalBooks;
    }

    // Metode static untuk mendapatkan informasi umum
    public static String getLibraryInfo() {
        return "Perpustakaan Digital - Total buku: " + totalBooks;
    }

    // Getter methods
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return isAvailable; }
    public int getYearPublished() { return yearPublished; }

    // Override toString untuk menampilkan informasi buku
    @Override
    public String toString() {
        // Implicit casting - int ke String saat concatenation
        return "'" + title + "' oleh " + author + " (" + yearPublished + ") - Rp" + price +
                " - " + (isAvailable ? "Tersedia" : "Dipinjam");
    }
}