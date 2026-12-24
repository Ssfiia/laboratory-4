package L4;

import java.util.ArrayList;
import java.util.List;

public class FilterMethod {

    public static <T> List<T> filter(List<T> list, Tester<T> test) {
        List<T> result = new ArrayList<>();
        for (T t : list) {
            if (test.test(t)) {
                result.add(t);
            }
        }
        return result;
    }
}