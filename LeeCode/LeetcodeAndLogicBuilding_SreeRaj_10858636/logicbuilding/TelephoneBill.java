package logicbuilding;

/**
 * @author 10858636
 * @date 28-11-2026 13:04
 */
public class TelephoneBill {
    public static int[] teleBill(int[] callTimes, int quota) {
        int localCharge = (int) (0.25 * callTimes[0]);
        int stdCharge = callTimes[1];
        int isdCharge = 10 * callTimes[2];
        int monthExp = localCharge + stdCharge + isdCharge;
        if (monthExp > quota) {
            return new int[]{1, monthExp - quota};
        } else
            return new int[]{0, monthExp};
    }
}
