import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.BinaryOperator;
import java.util.function.Supplier;
import java.util.function.BiConsumer;

public class Operations {
    public static <T, P> List<P> map(List<T> source, Function<T, P> action) {
        List<P> result = new ArrayList<P>();
        for (T item : source) {
            result.add(action.apply(item));
        }
        return result;
    }

    public static <T> List<T> filter(List<T> source, Predicate<T> check) {
        List<T> result = new ArrayList<T>();
        for (T item : source) {
            if (check.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    public static <T> T reduce(List<T> source, T start, BinaryOperator<T> combine) {
        if (start == null) {
            throw new IllegalArgumentException("Нужно начальное значение");
        }
        T result = start;
        for (T item : source) {
            result = combine.apply(result, item);
        }
        return result;
    }

    public static <T, P> P collect(List<T> source, Supplier<P> create, BiConsumer<P, T> insert) {
        P result = create.get();
        for (T item : source) {
            insert.accept(result, item);
        }
        return result;
    }
}
