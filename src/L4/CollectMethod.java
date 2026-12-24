package L4;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class CollectMethod {

    public static <T, P> P collect(List<T> source, Supplier<P> factory, BiConsumer<P, T> adder) {
        P collection = factory.get();
        for (T t : source) {
            adder.accept(collection, t);
        }
        return collection;
    }
}