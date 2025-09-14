public class LibraryDemo {

    public static void main(String[] args) {
        printHeader();

        demoBooks();
        demoMembers();
        demoTransactions();
        demoCastingAndMath();
        printStatistics();

        printFooter();
    }

    private static void printHeader() {
        System.out.println("==============================================");
        System.out.println("    SISTEM MANAJEMEN PERPUSTAKAAN DIGITAL");
        System.out.println("==============================================\n");
    }

    private static void printFooter() {
        System.out.println("\n==============================================");
        System.out.println("         SIMULASI SELESAI - TERIMA KASIH!");
        System.out.println("==============================================");
    }

    private static void demoBooks() {
        System.out.println("📚 KOLEKSI BUKU:");
        Book b1 = new Book("Java Programming", "James Gosling", 150000, 2020);
        Book b2 = new Book("Data Structures", "Robert Lafore", 200000, 2018);

        System.out.println(b1);
        System.out.println(b2);
        System.out.println("Total books: " + Book.getTotalBooks() + "\n");
    }

    private static void demoMembers() {
        System.out.println("👥 DAFTAR MEMBER:");
        Member m1 = new Member("S001", "Ahmad Fauzi", 'S', 100000);
        Member m2 = new Member("T001", "Dr. Sari Wijaya", 'T', 200000);

        System.out.println(m1.getMemberInfo());
        System.out.println(m2.getMemberInfo());
        System.out.println("Total members: " + Member.getTotalMembers() + "\n");
    }

    private static void demoTransactions() {
        System.out.println("📋 SIMULASI TRANSAKSI:");
        Member student = new Member("S001", "Ahmad Fauzi", 'S', 100000);
        Book book = new Book("Java Programming", "James Gosling", 150000, 2020);

        Transaction t1 = new Transaction(Transaction.generateTransactionId(), student, book, 7);
        if (t1.processBorrow()) {
            double fee = t1.getTotalFee();
            double finalPay = LibraryUtils.calculateFinalAmount(fee, student.getMemberType());
            System.out.println("Biaya pinjam: " + LibraryUtils.formatCurrency(fee));
            System.out.println("Total setelah diskon: " + LibraryUtils.formatCurrency(finalPay));
        }
        System.out.println("Total transaksi: " + Transaction.getTotalTransactions() + "\n");
    }

    private static void demoCastingAndMath() {
        System.out.println("🔄 CASTING & 🧮 OPERATOR:");
        double price = 150000.75;
        int rounded = (int) price; // explicit cast
        System.out.println("Harga asli: " + price + ", dibulatkan: " + rounded);

        int qty = 3;
        double subtotal = qty * price; // implicit cast
        double discount = subtotal * 0.1;
        double total = subtotal - discount;
        System.out.println("Subtotal: " + subtotal + ", Diskon 10%: " + discount);
        System.out.println("Total bayar: " + total + "\n");
    }

    private static void printStatistics() {
        System.out.println("📈 STATISTIK PERPUSTAKAAN:");
        LibraryUtils.printLibraryStatistics();
    }
}
