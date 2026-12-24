package L4;
import java.util.List;

public class MaxFinder {

    public static double maxOfBoxes(List<? extends Box<? extends Number>> boxes) {
        double max = Double.NEGATIVE_INFINITY;
        for (Box<? extends Number> b : boxes) {
            Number n = b.take();
            if (n != null && n.doubleValue() > max) {
                max = n.doubleValue();
            }
        }
        return max;
    }
}