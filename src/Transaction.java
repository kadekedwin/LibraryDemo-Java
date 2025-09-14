// Transaction.java - Kelas untuk merepresentasikan transaksi peminjaman
public class Transaction {
    // Variabel instance dengan tipe data objek dan primitif
    private String transactionId;
    private Member member;
    private Book book;
    private int borrowDays;
    private double totalFee;
    private boolean isCompleted;

    // Variabel static
    private static int totalTransactions = 0;
    private static final int DEFAULT_BORROW_PERIOD = 7; // hari

    // Constructor dengan parameter - menunjukkan penggunaan objek sebagai parameter
    public Transaction(String transactionId, Member member, Book book, int borrowDays) {
        this.transactionId = transactionId;
        this.member = member;
        this.book = book;
        this.borrowDays = borrowDays;
        this.isCompleted = false;
        this.totalFee = 0.0;
        totalTransactions++;
    }

    // Constructor overload - default borrowing period
    public Transaction(String transactionId, Member member, Book book) {
        this(transactionId, member, book, DEFAULT_BORROW_PERIOD);
    }

    // Metode dengan parameter dan nilai balik - operator matematika dan casting
    public boolean processBorrow() {
        // Menunjukkan pernyataan IF dan perbandingan boolean
        if (member.canBorrowMore() && book.isAvailable() && member.isActive()) {
            // Proses peminjaman
            String borrowResult = book.borrowBook();
            member.borrowBook();

            // Calculating basic fee - implicit casting dari int ke double
            totalFee = borrowDays * 1000.0; // Rp 1000 per hari

            System.out.println("✓ Transaksi berhasil: " + borrowResult);
            System.out.println("✓ Periode peminjaman: " + borrowDays + " hari");
            System.out.println("✓ Biaya total: Rp" + totalFee);

            return true;
        } else {
            System.out.println("✗ Transaksi gagal!");

            // Nested if untuk menentukan alasan kegagalan
            if (!member.isActive()) {
                System.out.println("  - Member tidak aktif");
            }
            if (!member.canBorrowMore()) {
                System.out.println("  - Member sudah mencapai batas maksimal peminjaman");
            }
            if (!book.isAvailable()) {
                System.out.println("  - Buku sedang dipinjam orang lain");
            }

            return false;
        }
    }

    // Metode untuk mengembalikan buku dengan perhitungan denda
    public double processReturn(int actualDays) {
        double lateFee = 0.0;

        // Menunjukkan operator matematika dan perbandingan
        if (actualDays > borrowDays) {
            int lateDays = actualDays - borrowDays;

            // Explicit casting untuk perhitungan
            lateFee = book.calculateLateFee(lateDays);

            System.out.println("⚠ Keterlambatan " + lateDays + " hari");
            System.out.println("⚠ Denda: Rp" + lateFee);
        }

        // Proses pengembalian
        book.returnBook();
        member.returnBook();
        this.isCompleted = true;

        double totalPayment = totalFee + lateFee;
        System.out.println("✓ Buku berhasil dikembalikan");
        System.out.println("✓ Total pembayaran: Rp" + totalPayment);

        return totalPayment;
    }

    // Metode tanpa parameter - menunjukkan lingkup variabel
    public String getTransactionSummary() {
        // Variabel lokal
        String status = isCompleted ? "Selesai" : "Berlangsung";
        String bookInfo = book.getTitle() + " oleh " + book.getAuthor();
        String memberInfo = member.getName() + " (" + member.getMemberId() + ")";

        return "ID: " + transactionId + " | " + memberInfo + " | " + bookInfo +
                " | " + borrowDays + " hari | Rp" + totalFee + " | " + status;
    }

    // Metode untuk cek apakah transaksi terlambat
    public boolean isOverdue(int currentDay) {
        return !isCompleted && currentDay > borrowDays;
    }

    // Metode static - dapat dipanggil tanpa objek
    public static int getTotalTransactions() {
        return totalTransactions;
    }

    // Metode static untuk generate ID transaksi
    public static String generateTransactionId() {
        // Explicit casting dari int ke String via concatenation
        return "TXN" + (totalTransactions + 1);
    }

    // Getter methods
    public String getTransactionId() { return transactionId; }
    public Member getMember() { return member; }
    public Book getBook() { return book; }
    public int getBorrowDays() { return borrowDays; }
    public double getTotalFee() { return totalFee; }
    public boolean isCompleted() { return isCompleted; }
}