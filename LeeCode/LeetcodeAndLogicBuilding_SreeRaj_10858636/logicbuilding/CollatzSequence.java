package logicbuilding;

/**
 * @author 10858636
 * @date 27-11-2026 18:12
 */
public class CollatzSequence {
    public static void collatzSequence(int i) {
        if (i < 1) {
            System.out.println("value must be greater than 0");
            return;
        }
        System.out.println(i);
        while (i != 1) {
            if (i % 2 == 0) {
                i = i / 2;
            } else {
                i = 3 * i + 1;
            }
            System.out.println(i);
            if (i == 1)
                return;
        }
    }
}
