public class Module_7 {
    public static void main(String[] args) {
        int angka = 14;

        if (angka > 10 && angka < 1) {
            System.out.println("Angka di luar Jangkauan");
        }
        else if (angka %2 == 0) {
            System.out.println("genap");
        } else if (angka %2 != 0) {
            System.out.println("ganjil");
        }

    }
}
