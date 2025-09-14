// LibraryDemo.java - Kelas utama untuk menjalankan simulasi perpustakaan
public class LibraryDemo {

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("    SISTEM MANAJEMEN PERPUSTAKAAN DIGITAL");
        System.out.println("==============================================\n");

        // ========== PEMBUATAN OBJEK BUKU ==========
        // Menunjukkan penggunaan constructor dengan berbagai tipe data
        System.out.println("📚 MEMBUAT KOLEKSI BUKU:");
        Book book1 = new Book("Java Programming", "James Gosling", 150000.0, 2020);
        Book book2 = new Book("Data Structures", "Robert Lafore", 200000.0, 2018);
        Book book3 = new Book("Database Systems", "Elmasri & Navathe", 180000.0, 2010);

        // Menampilkan informasi buku - implicit casting dalam toString()
        System.out.println("1. " + book1);
        System.out.println("2. " + book2);
        System.out.println("3. " + book3);

        // Menunjukkan metode static dari kelas Book
        System.out.println("\n" + Book.getLibraryInfo());
        System.out.println();

        // ========== PEMBUATAN OBJEK MEMBER ==========
        // Menunjukkan penggunaan char dan berbagai tipe data
        System.out.println("👥 MENDAFTARKAN MEMBER:");
        Member student1 = new Member("S001", "Ahmad Fauzi", 'S', 100000.0);
        Member teacher1 = new Member("T001", "Dr. Sari Wijaya", 'T', 200000.0);
        Member general1 = new Member("G001", "Budi Santoso", 'G', 75000.0);

        System.out.println("1. " + student1.getMemberInfo());
        System.out.println("2. " + teacher1.getMemberInfo());
        System.out.println("3. " + general1.getMemberInfo());
        System.out.println();

        // ========== DEMONSTRASI METODE STATIC DARI UTILS ==========
        System.out.println("🔧 MENGGUNAKAN LIBRARY UTILITIES:");

        // Validasi ID member
        String testId = "S001";
        boolean isValid = LibraryUtils.isValidMemberId(testId);
        System.out.println("ID '" + testId + "' valid: " + isValid);

        // Menghitung usia buku - casting dan operator matematika
        int bookAge = LibraryUtils.calculateBookAge(book3.getYearPublished());
        System.out.println("Buku '" + book3.getTitle() + "' berusia " + bookAge + " tahun");

        // Kategori buku berdasarkan rating
        double rating = 8.5;
        String category = LibraryUtils.getBookCategory(rating);
        System.out.println("Rating " + rating + " termasuk kategori: " + category);
        System.out.println();

        // ========== SIMULASI TRANSAKSI PEMINJAMAN ==========
        System.out.println("📋 SIMULASI TRANSAKSI:");

        // Transaksi 1: Student meminjam buku
        String txnId1 = Transaction.generateTransactionId();
        Transaction txn1 = new Transaction(txnId1, student1, book1, 10);

        System.out.println("--- Transaksi 1: Student Meminjam Buku ---");
        boolean success1 = txn1.processBorrow();

        if (success1) {
            // Menunjukkan perhitungan diskon menggunakan metode static
            double originalFee = txn1.getTotalFee();
            double discount = LibraryUtils.calculateDiscount(student1.getMemberType(), originalFee);
            double finalAmount = LibraryUtils.calculateFinalAmount(originalFee, student1.getMemberType());

            System.out.println("Biaya original: " + LibraryUtils.formatCurrency(originalFee));
            System.out.println("Diskon student: " + LibraryUtils.formatCurrency(discount));
            System.out.println("Total akhir: " + LibraryUtils.formatCurrency(finalAmount));
        }
        System.out.println();

        // Transaksi 2: Teacher meminjam buku
        String txnId2 = Transaction.generateTransactionId();
        Transaction txn2 = new Transaction(txnId2, teacher1, book2);

        System.out.println("--- Transaksi 2: Teacher Meminjam Buku ---");
        boolean success2 = txn2.processBorrow();
        System.out.println();

        // Transaksi 3: General member mencoba meminjam buku yang sudah dipinjam
        String txnId3 = Transaction.generateTransactionId();
        Transaction txn3 = new Transaction(txnId3, general1, book1, 5);

        System.out.println("--- Transaksi 3: General Member (Buku Tidak Tersedia) ---");
        boolean success3 = txn3.processBorrow();
        System.out.println();

        // ========== MENUNJUKKAN KONDISI DAN PERBANDINGAN BOOLEAN ==========
        System.out.println("🔍 PENGECEKAN KONDISI DAN STATUS:");

        // Cek apakah member bisa meminjam lebih banyak
        System.out.println("Ahmad (Student) bisa meminjam lagi: " + student1.canBorrowMore());
        System.out.println("Dr. Sari (Teacher) bisa meminjam lagi: " + teacher1.canBorrowMore());

        // Cek buku lama - metode instance
        System.out.println("Buku Database Systems adalah buku lama: " + book3.isOldBook());
        System.out.println("Buku Java Programming adalah buku lama: " + book1.isOldBook());

        // Cek kelayakan reward menggunakan metode static utility
        System.out.println("Ahmad eligible untuk reward: " +
                LibraryUtils.isEligibleForReward(student1));
        System.out.println("Dr. Sari eligible untuk reward: " +
                LibraryUtils.isEligibleForReward(teacher1));
        System.out.println();

        // ========== SIMULASI PENGEMBALIAN BUKU ==========
        System.out.println("📤 SIMULASI PENGEMBALIAN BUKU:");

        // Student mengembalikan buku terlambat - menunjukkan perhitungan denda
        System.out.println("--- Ahmad mengembalikan buku (terlambat 3 hari) ---");
        int actualDays = 13; // Dipinjam 10 hari, dikembalikan hari ke-13
        double totalPayment = txn1.processReturn(actualDays);

        // Member membayar denda
        boolean paymentSuccess = student1.payFine(totalPayment);
        System.out.println("Pembayaran berhasil: " + paymentSuccess);
        System.out.println("Saldo Ahmad setelah pembayaran: Rp" + student1.getBalance());
        System.out.println();

        // Teacher mengembalikan buku tepat waktu
        System.out.println("--- Dr. Sari mengembalikan buku (tepat waktu) ---");
        double teacherPayment = txn2.processReturn(7); // Default borrowing period
        System.out.println();

        // ========== MENUNJUKKAN VARIABEL STATIC VS INSTANCE ==========
        System.out.println("📊 PERBANDINGAN VARIABEL STATIC vs INSTANCE:");

        // Variabel static - sama untuk semua objek
        System.out.println("Total books (static): " + Book.getTotalBooks());
        System.out.println("Total members (static): " + Member.getTotalMembers());
        System.out.println("Total transactions (static): " + Transaction.getTotalTransactions());

        // Variabel instance - berbeda untuk setiap objek
        System.out.println("\nVariabel Instance per Member:");
        System.out.println("- Ahmad meminjam " + student1.getBooksBorrowed() + " buku");
        System.out.println("- Dr. Sari meminjam " + teacher1.getBooksBorrowed() + " buku");
        System.out.println("- Budi meminjam " + general1.getBooksBorrowed() + " buku");
        System.out.println();

        // ========== RINGKASAN TRANSAKSI ==========
        System.out.println("📋 RINGKASAN TRANSAKSI:");
        System.out.println("1. " + txn1.getTransactionSummary());
        System.out.println("2. " + txn2.getTransactionSummary());
        System.out.println("3. " + txn3.getTransactionSummary());
        System.out.println();

        // ========== MENUNJUKKAN PENGGUNAAN CASTING ==========
        System.out.println("🔄 DEMONSTRASI CASTING:");

        // Explicit casting - double ke int
        double bookPrice = book1.getPrice();
        int roundedPrice = (int) bookPrice;
        System.out.println("Harga buku asli: Rp" + bookPrice);
        System.out.println("Harga dibulatkan (explicit cast): Rp" + roundedPrice);

        // Implicit casting - int ke double dalam operasi
        int days = 5;
        double rate = 1500.5;
        double calculation = days * rate; // int otomatis menjadi double
        System.out.println("Perhitungan (implicit cast): " + days + " × " + rate + " = " + calculation);

        // Casting dalam operasi String
        char memberType = student1.getMemberType();
        String typeString = "Member type: " + memberType; // char ke String
        System.out.println(typeString);
        System.out.println();

        // ========== PENGGUNAAN OPERATOR MATEMATIKA ==========
        System.out.println("🧮 DEMONSTRASI OPERATOR MATEMATIKA:");

        // Berbagai operator matematika
        double basePrice = 100000.0;
        int quantity = 3;
        double discount = 0.15; // 15%

        double subtotal = basePrice * quantity; // Perkalian
        double discountAmount = subtotal * discount; // Perkalian untuk diskon
        double afterDiscount = subtotal - discountAmount; // Pengurangan
        double tax = afterDiscount * 0.1; // 10% pajak
        double finalTotal = afterDiscount + tax; // Penambahan

        System.out.println("Base price: Rp" + basePrice);
        System.out.println("Quantity: " + quantity);
        System.out.println("Subtotal (base × qty): Rp" + subtotal);
        System.out.println("Discount 15%: Rp" + discountAmount);
        System.out.println("After discount: Rp" + afterDiscount);
        System.out.println("Tax 10%: Rp" + tax);
        System.out.println("Final total: Rp" + finalTotal);

        // Operator increment/decrement
        int counter = 10;
        System.out.println("Counter awal: " + counter);
        System.out.println("Pre-increment: " + (++counter)); // Sekarang 11
        System.out.println("Post-increment: " + (counter++)); // Tampil 11, sekarang 12
        System.out.println("Counter akhir: " + counter); // 12
        System.out.println();

        // ========== LINGKUP VARIABEL ==========
        System.out.println("🎯 DEMONSTRASI LINGKUP VARIABEL:");

        // Variabel lokal dalam metode main
        String localMessage = "Ini adalah variabel lokal di main()";
        boolean isLocalVariable = true;

        System.out.println("Variabel lokal: " + localMessage);
        System.out.println("Boolean lokal: " + isLocalVariable);

        // Mengakses variabel instance melalui objek
        System.out.println("Variabel instance book1.title: " + book1.getTitle());
        System.out.println("Variabel instance student1.name: " + student1.getName());

        // Mengakses variabel static tanpa objek
        System.out.println("Variabel static Book.totalBooks: " + Book.getTotalBooks());
        System.out.println("Variabel static Member.totalMembers: " + Member.getTotalMembers());
        System.out.println();

        // ========== DEMONSTRASI IF DAN KONDISI KOMPLEKS ==========
        System.out.println("🔀 DEMONSTRASI KONDISI IF KOMPLEKS:");

        // Kondisi sederhana
        if (student1.getBalance() > 50000) {
            System.out.println("✓ Ahmad memiliki saldo yang cukup");
        } else {
            System.out.println("✗ Ahmad perlu menambah saldo");
        }

        // Kondisi nested
        if (teacher1.isActive()) {
            if (teacher1.canBorrowMore()) {
                System.out.println("✓ Dr. Sari dapat meminjam buku tambahan");
            } else {
                System.out.println("⚠ Dr. Sari sudah mencapai batas maksimal");
            }
        } else {
            System.out.println("✗ Dr. Sari tidak aktif");
        }

        // Kondisi dengan operator logical
        boolean canGetDiscount = (student1.getMemberType() == 'S' || student1.getMemberType() == 'T')
                && student1.isActive() && student1.getBalance() > 0;

        if (canGetDiscount) {
            System.out.println("✓ Ahmad berhak mendapat diskon");
        } else {
            System.out.println("✗ Ahmad tidak berhak mendapat diskon");
        }
        System.out.println();

        // ========== MENAMBAHKAN BUKU DAN MEMBER BARU ==========
        System.out.println("➕ MENAMBAH KOLEKSI DAN MEMBER:");

        // Menambah buku baru untuk menunjukkan increment variabel static
        Book book4 = new Book("Algoritma dan Pemrograman", "Rinaldi Munir", 175000.0, 2019);
        System.out.println("Buku baru ditambahkan: " + book4.getTitle());

        // Member baru
        Member student2 = new Member("S002", "Siti Nurhaliza", 'S', 150000.0);
        System.out.println("Member baru: " + student2.getName());

        // Menunjukkan perubahan variabel static
        System.out.println("Total buku sekarang: " + Book.getTotalBooks());
        System.out.println("Total member sekarang: " + Member.getTotalMembers());
        System.out.println();

        // ========== STATISTIK AKHIR ==========
        System.out.println("📈 STATISTIK AKHIR PERPUSTAKAAN:");
        LibraryUtils.printLibraryStatistics();

        // Informasi detail semua member
        System.out.println("\n👥 DAFTAR SEMUA MEMBER:");
        System.out.println("1. " + student1.getMemberInfo());
        System.out.println("2. " + teacher1.getMemberInfo());
        System.out.println("3. " + general1.getMemberInfo());
        System.out.println("4. " + student2.getMemberInfo());

        // Status ketersediaan buku
        System.out.println("\n📚 STATUS BUKU:");
        System.out.println("1. " + book1);
        System.out.println("2. " + book2);
        System.out.println("3. " + book3);
        System.out.println("4. " + book4);

        System.out.println("\n==============================================");
        System.out.println("         SIMULASI SELESAI - TERIMA KASIH!");
        System.out.println("==============================================");

        /*
         * RINGKASAN KONSEP YANG DITUNJUKKAN:
         * ✓ Tipe data: int, double, boolean, char, String, objek
         * ✓ Variabel: instance, static, lokal
         * ✓ Operator matematika: +, -, *, /, %, ++, --, +=, -=
         * ✓ Casting: implicit (int→double, char→String) dan explicit (double→int)
         * ✓ Metode: dengan parameter, tanpa parameter, dengan return value
         * ✓ Lingkup variabel: lokal vs instance vs static
         * ✓ Pernyataan IF: sederhana, nested, dengan operator logical
         * ✓ Static vs non-static: metode dan variabel
         * ✓ Perbandingan boolean: ==, >, <, &&, ||, !
         */
    }
}