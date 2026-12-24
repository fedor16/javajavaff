import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Actions {
    public static class WordLength implements Function<String, Integer> {
        public Integer apply(String word) {
            return word.length();
        }
    }

    public static class Absolute implements Function<Integer, Long> {
        public Long apply(Integer number) {
            long value = number;
            if (value < 0) {
                return -value;
            }
            return value;
        }
    }

    public static class Maximum implements Function<int[], Integer> {
        public Integer apply(int[] values) {
            int max = values[0];
            for (int i = 1; i < values.length; i++) {
                if (values[i] > max) {
                    max = values[i];
                }
            }
            return max;
        }
    }

    public static class ShortWord implements Predicate<String> {
        public boolean test(String word) {
            return word.length() < 3;
        }
    }

    public static class Positive implements Predicate<Integer> {
        public boolean test(Integer number) {
            return number > 0;
        }
    }

    public static class NoPositive implements Predicate<int[]> {
        public boolean test(int[] values) {
            for (int value : values) {
                if (value > 0) {
                    return false;
                }
            }
            return true;
        }
    }

    public static class Join implements BinaryOperator<String> {
        public String apply(String first, String second) {
            return first + second;
        }
    }

    public static class ToLong implements Function<Integer, Long> {
        public Long apply(Integer number) {
            return number.longValue();
        }
    }

    public static class RowSize implements Function<List<Integer>, Long> {
        public Long apply(List<Integer> row) {
            return (long) row.size();
        }
    }

    public static class Sum implements BinaryOperator<Long> {
        public Long apply(Long first, Long second) {
            return first + second;
        }
    }

    public static class SignGroups implements Supplier<List<List<Integer>>> {
        public List<List<Integer>> get() {
            List<List<Integer>> groups = new ArrayList<List<Integer>>();
            groups.add(new ArrayList<Integer>());
            groups.add(new ArrayList<Integer>());
            return groups;
        }
    }

    public static class AddBySign implements BiConsumer<List<List<Integer>>, Integer> {
        public void accept(List<List<Integer>> groups, Integer number) {
            if (number > 0) {
                groups.get(0).add(number);
            } else if (number < 0) {
                groups.get(1).add(number);
            }
        }
    }

    public static class WordGroups implements Supplier<List<List<String>>> {
        public List<List<String>> get() {
            return new ArrayList<List<String>>();
        }
    }

    public static class AddByLength implements BiConsumer<List<List<String>>, String> {
        public void accept(List<List<String>> groups, String word) {
            for (List<String> group : groups) {
                if (group.get(0).length() == word.length()) {
                    group.add(word);
                    return;
                }
            }
            List<String> group = new ArrayList<String>();
            group.add(word);
            groups.add(group);
        }
    }

    public static class UniqueWords implements Supplier<LinkedHashSet<String>> {
        public LinkedHashSet<String> get() {
            return new LinkedHashSet<String>();
        }
    }

    public static class AddWord implements BiConsumer<LinkedHashSet<String>, String> {
        public void accept(LinkedHashSet<String> words, String word) {
            words.add(word);
        }
    }
}
