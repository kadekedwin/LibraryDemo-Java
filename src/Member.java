// Member.java - Kelas untuk merepresentasikan anggota perpustakaan
public class Member {
    // Variabel instance dengan berbagai tipe data
    private String memberId;
    private String name;
    private char memberType; // 'S' untuk Student, 'T' untuk Teacher, 'G' untuk General
    private double balance;
    private int booksBorrowed;
    private boolean isActive;

    // Variabel static
    private static int totalMembers = 0;
    private static final int MAX_BOOKS_STUDENT = 3;
    private static final int MAX_BOOKS_TEACHER = 5;
    private static final int MAX_BOOKS_GENERAL = 2;

    // Constructor dengan parameter - menunjukkan tipe data primitif dan objek
    public Member(String memberId, String name, char memberType, double initialBalance) {
        this.memberId = memberId;
        this.name = name;
        this.memberType = memberType;
        this.balance = initialBalance;
        this.booksBorrowed = 0;
        this.isActive = true;
        totalMembers++; // Increment variabel static
    }

    // Metode dengan parameter dan nilai balik - operator matematika dan casting
    public boolean canBorrowMore() {
        int maxAllowed;

        // Menunjukkan pernyataan IF dan perbandingan
        if (memberType == 'S') {
            maxAllowed = MAX_BOOKS_STUDENT;
        } else if (memberType == 'T') {
            maxAllowed = MAX_BOOKS_TEACHER;
        } else {
            maxAllowed = MAX_BOOKS_GENERAL;
        }

        // Perbandingan boolean
        return booksBorrowed < maxAllowed && isActive;
    }

    // Metode untuk menambah saldo - operator matematika
    public void addBalance(double amount) {
        if (amount > 0) {
            this.balance += amount; // Operator +=
        }
    }

    // Metode untuk membayar denda - menunjukkan casting dan operator
    public boolean payFine(double fineAmount) {
        if (balance >= fineAmount) {
            balance -= fineAmount; // Operator -=

            // Explicit casting dari double ke int untuk logging
            int roundedFine = (int) fineAmount;
            System.out.println("Denda sebesar Rp" + roundedFine + " telah dibayar");
            return true;
        } else {
            return false;
        }
    }

    // Metode tanpa parameter - menunjukkan lingkup variabel
    public String getMemberInfo() {
        // Variabel lokal
        String typeDescription;
        String status = isActive ? "Aktif" : "Tidak Aktif";

        // Nested if untuk menentukan tipe member
        if (memberType == 'S') {
            typeDescription = "Mahasiswa";
        } else if (memberType == 'T') {
            typeDescription = "Dosen";
        } else {
            typeDescription = "Umum";
        }

        return "ID: " + memberId + " | " + name + " (" + typeDescription + ") | " +
                "Saldo: Rp" + balance + " | Buku dipinjam: " + booksBorrowed + " | " + status;
    }

    // Metode untuk meminjam buku
    public void borrowBook() {
        if (canBorrowMore()) {
            booksBorrowed++;
        }
    }

    // Metode untuk mengembalikan buku
    public void returnBook() {
        if (booksBorrowed > 0) {
            booksBorrowed--;
        }
    }

    // Metode static - dapat dipanggil tanpa objek
    public static int getTotalMembers() {
        return totalMembers;
    }

    // Metode static untuk mendapatkan batas maksimal berdasarkan tipe
    public static int getMaxBooksForType(char type) {
        switch (type) {
            case 'S': return MAX_BOOKS_STUDENT;
            case 'T': return MAX_BOOKS_TEACHER;
            case 'G': return MAX_BOOKS_GENERAL;
            default: return 1;
        }
    }

    // Getter methods
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public char getMemberType() { return memberType; }
    public double getBalance() { return balance; }
    public int getBooksBorrowed() { return booksBorrowed; }
    public boolean isActive() { return isActive; }

    // Setter untuk mengaktifkan/menonaktifkan member
    public void setActive(boolean active) {
        this.isActive = active;
    }
}