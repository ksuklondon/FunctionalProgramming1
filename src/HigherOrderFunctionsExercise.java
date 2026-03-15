import java.util.function.Function;
import java.util.function.Predicate;
import java.util.List;
import java.util.ArrayList;

public class HigherOrderFunctionsExercise {

    // Metoda pomocnicza – filtruje listę za pomocą Predicate
    public static <T> List<T> filterList(List<T> input, Predicate<T> condition) {
        List<T> result = new ArrayList<>();
        for (T item : input) {
            if (condition.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    // Metoda pomocnicza – transformuje listę za pomocą Function
    public static <T, R> List<R> mapList(List<T> input, Function<T, R> mapper) {
        List<R> result = new ArrayList<>();
        for (T item : input) {
            result.add(mapper.apply(item));
        }
        return result;
    }

    // Funkcja wyższego rzędu – przyjmuje Function i Predicate jako parametry.
    // Krok 1: filtruje listę przy użyciu condition
    // Krok 2: transformuje przefiltrowaną listę przy użyciu mapper
    public static <T, R> List<R> transformList(
            List<T> input,
            Function<T, R> mapper,
            Predicate<T> condition) {

        List<T> filtered = filterList(input, condition);  // krok 1: filtrowanie
        return mapList(filtered, mapper);                  // krok 2: transformacja
    }

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Predicate: true jeśli liczba jest nieparzysta (reszta z dzielenia != 0)
        Predicate<Integer> checkIfOdd = n -> n % 2 != 0;

        // Function: mnoży liczbę przez 10
        Function<Integer, Integer> multiplyNumber = n -> n * 10;

        // Filtruje nieparzyste [1,3,5,7,9], następnie mnoży przez 10
        List<Integer> results = transformList(numbers, multiplyNumber, checkIfOdd);
        System.out.println(results);
    }
}