package L4;

import java.util.List;
import java.util.function.BiFunction;

public class ReduceMethod {

    public static <T, R> R reduce(List<T> list, R identity, BiFunction<R, T, R> reducer) {
        R result = identity;
        for (T t : list) {
            result = reducer.apply(result, t);
        }
        return result;
    }
}