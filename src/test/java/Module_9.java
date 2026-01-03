
import java.util.Arrays;

public class Module_9 {

    public static boolean isAnagramMultiple(String... strings) {
        if (strings == null || strings.length < 2) {
            return false;

    }
        char[] base = strings[0].toLowerCase().toCharArray();
        Arrays.sort(base);

        for (int i = 1; i < strings.length; i++) {
            if (strings[i] == null || strings[i].length() != strings[0].length()) {
                return false;
            }
            char[] current = strings[i].toLowerCase().toCharArray();
            Arrays.sort(current);

            if (!Arrays.equals(base, current)) {
                return false;
            }
        }

        return true;
        }

    public static void main(String[] args) {


        System.out.println(isAnagramMultiple("ayam", "maya", "saya"));
        System.out.println(isAnagramMultiple("lama", "mala", "alam"));
    }
}
