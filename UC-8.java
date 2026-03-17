import java.util.HashMap;
import java.util.Map;

public class STEPBannerApp {

    public static Map<Character, String[]> buildCharacterMap() {

        Map<Character, String[]> map = new HashMap<>();

        map.put('O', new String[]{
                "  *****  ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *     * ",
                " *     * ",
                "  *****  "
        });

        map.put('P', new String[]{
                " *****   ",
                " *    *  ",
                " *    *  ",
                " *****   ",
                " *       ",
                " *       ",
                " *       "
        });

        map.put('S', new String[]{
                "  *****  ",
                " *       ",
                " *       ",
                "  *****  ",
                "       * ",
                "       * ",
                "  *****  "
        });

        return map;
    }


    public static void printBanner(String message,
                                   Map<Character, String[]> charMap) {

        for (int row = 0; row < 7; row++) {

            StringBuilder line = new StringBuilder();

            for (char ch : message.toCharArray()) {
                String[] pattern = charMap.get(ch);
                line.append(pattern[row]);
            }

            System.out.println(line.toString());
        }
    }

  
    public static void main(String[] args) {

        Map<Character, String[]> characterMap =
                buildCharacterMap();

        printBanner("OOPS", characterMap);
    }
}