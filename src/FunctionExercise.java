import java.util.function.Function;
import java.util.List;
import java.util.ArrayList;

public class FunctionExercise {

    // Metoda generyczna <T,R> transformująca każdy element listy.
    // mapper.apply(item) wywołuje jedyną metodę abstrakcyjną Function<T,R>.
    public static <T, R> List<R> mapList(List<T> input, Function<T, R> mapper) {
        List<R> result = new ArrayList<>();
        for (T item : input) {
            result.add(mapper.apply(item));  // wywołanie Function
        }
        return result;
    }

    public static void main(String[] args) {
        List<String> names = List.of("Anna", "Jan", "Alicja", "Piotr", "Andrzej");

        // Function String -> String: zamienia wszystkie litery na wielkie
        Function<String, String> toUpperCase = String::toUpperCase;

        // Function String -> Integer: zwraca długość imienia
        Function<String, Integer> toNamesLength = String::length;

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Bazowa funkcja: Integer -> hex String (np. 10 -> "a")
        Function<Integer, String> iToHex = Integer::toHexString;

        // Dodanie cudzysłowów do napisu
        Function<String, String> addQuote = s -> "\"" + s + "\"";

        // andThen: najpierw hex, potem cudzysłów, potem uppercase
        // Kolejność: Integer -> "a" -> "\"a\"" -> "\"A\""
        Function<Integer, String> iToQuotedUpperHex =
                iToHex.andThen(addQuote).andThen(String::toUpperCase);

        // compose: addQuote.compose(iToHex) -> najpierw iToHex, potem addQuote
        // f.compose(g) oznacza f(g(x)) – g wykonuje się jako pierwsze
        // Kolejność: Integer -> "a" -> "\"a\""
        Function<Integer, String> iToQuotedHex = addQuote.compose(iToHex);

        System.out.println("Uppercase names:       " + mapList(names, toUpperCase));
        System.out.println("Name lengths:          " + mapList(names, toNamesLength));
        System.out.println("Quoted upper hex:      " + mapList(numbers, iToQuotedUpperHex));
        System.out.println("Quoted hex (compose):  " + mapList(numbers, iToQuotedHex));
    }
}
