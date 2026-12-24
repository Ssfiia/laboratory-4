package L4;

import java.util.ArrayList;
import java.util.List;

public class MapMethod {

    public static <T, P> List<P> map(List<T> list, Applier<T, P> fn) {
        List<P> result = new ArrayList<>();
        for (T t : list) {
            result.add(fn.apply(t));
        }
        return result;
    }
}