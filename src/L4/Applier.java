package L4;

@FunctionalInterface
public interface Applier<T, P> {
    P apply(T value);
}