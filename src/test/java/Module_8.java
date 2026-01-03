import java.util.Arrays;

public class Module_8 {
    public static void main(String[] args) {

        String[] arrayWarna = {"hitam", "biru", "putih", "merah", "kuning"};
        for (String warna: arrayWarna)
        {if (warna == "putih") continue;
            System.out.println("Warnanya adalah: " + warna);
            System.out.println(warna);
        }



    }
}
