// LibraryUtils.java - Kelas utility dengan metode static
public class LibraryUtils {

    // Konstanta static untuk perhitungan
    private static final double DISCOUNT_STUDENT = 0.2; // 20% discount
    private static final double DISCOUNT_TEACHER = 0.15; // 15% discount
    private static final double TAX_RATE = 0.1; // 10% tax

    // Private constructor untuk mencegah instantiation
    private LibraryUtils() {
        // Utility class tidak perlu di-instantiate
    }

    // Metode static untuk menghitung diskon berdasarkan tipe member
    public static double calculateDiscount(char memberType, double originalAmount) {
        double discountRate = 0.0;

        // Menunjukkan pernyataan IF dan perbandingan
        if (memberType == 'S') {
            discountRate = DISCOUNT_STUDENT;
        } else if (memberType == 'T') {
            discountRate = DISCOUNT_TEACHER;
        }
        // memberType 'G' (General) tidak dapat diskon

        // Operator matematika
        double discountAmount = originalAmount * discountRate;
        return discountAmount;
    }

    // Metode static untuk menghitung total akhir dengan pajak
    public static double calculateFinalAmount(double amount, char memberType) {
        // Hitung diskon terlebih dahulu
        double discount = calculateDiscount(memberType, amount);
        double afterDiscount = amount - discount;

        // Hitung pajak - explicit casting untuk demo
        double tax = afterDiscount * TAX_RATE;
        double finalAmount = afterDiscount + tax;

        return finalAmount;
    }

    // Metode static untuk validasi ID member - menunjukkan operasi String
    public static boolean isValidMemberId(String memberId) {
        // Menunjukkan pernyataan IF dan operasi boolean
        if (memberId == null || memberId.length() < 3) {
            return false;
        }

        // Cek apakah dimulai dengan huruf yang benar
        char firstChar = memberId.charAt(0);
        boolean validPrefix = (firstChar == 'S' || firstChar == 'T' || firstChar == 'G');

        return validPrefix && memberId.length() <= 10;
    }

    // Metode static untuk konversi rating buku ke kategori
    public static String getBookCategory(double rating) {
        // Menunjukkan casting dan perbandingan
        int roundedRating = (int) Math.round(rating); // Explicit casting

        if (roundedRating >= 9) {
            return "Excellent";
        } else if (roundedRating >= 7) {
            return "Good";
        } else if (roundedRating >= 5) {
            return "Average";
        } else {
            return "Poor";
        }
    }

    // Metode static untuk menghitung usia buku
    public static int calculateBookAge(int publishYear) {
        final int CURRENT_YEAR = 2024; // Konstanta lokal

        // Operator matematika sederhana
        int age = CURRENT_YEAR - publishYear;

        // Pastikan tidak negatif
        return age < 0 ? 0 : age;
    }

    // Metode static untuk format currency
    public static String formatCurrency(double amount) {
        // Implicit casting dalam String concatenation
        return "Rp " + String.format("%.2f", amount);
    }

    // Metode static untuk generate laporan statistik
    public static void printLibraryStatistics() {
        System.out.println("=== STATISTIK PERPUSTAKAAN ===");
        System.out.println("Total Buku: " + Book.getTotalBooks());
        System.out.println("Total Member: " + Member.getTotalMembers());
        System.out.println("Total Transaksi: " + Transaction.getTotalTransactions());

        // Menunjukkan operator matematika dan casting
        int totalItems = Book.getTotalBooks() + Member.getTotalMembers();
        double avgTransactionPerMember = Member.getTotalMembers() > 0 ?
                (double) Transaction.getTotalTransactions() / Member.getTotalMembers() : 0.0;

        System.out.println("Total Item: " + totalItems);
        System.out.println("Rata-rata Transaksi per Member: " +
                String.format("%.2f", avgTransactionPerMember));
        System.out.println("===============================");
    }

    // Metode static untuk cek apakah member memenuhi syarat reward
    public static boolean isEligibleForReward(Member member) {
        // Menunjukkan operasi boolean kompleks
        boolean hasGoodBalance = member.getBalance() >= 50000;
        boolean isActive = member.isActive();
        boolean isVipMember = (member.getMemberType() == 'T' || member.getMemberType() == 'S');

        // Kombinasi kondisi boolean
        return hasGoodBalance && isActive && isVipMember;
    }

    // Metode static untuk konversi char ke deskripsi member type
    public static String getMemberTypeDescription(char memberType) {
        switch (memberType) {
            case 'S':
                return "Student (Mahasiswa)";
            case 'T':
                return "Teacher (Dosen)";
            case 'G':
                return "General (Umum)";
            default:
                return "Unknown";
        }
    }
}