import java.util.function.Predicate;
import java.util.List;
import java.util.ArrayList;

public class PredicateExercise {

    // Zwraca Predicate sprawdzający, czy napis zaczyna się od podanej litery.
    // 'letter' musi być effectively final, aby lambda mogła ją przechwycić.
    public static Predicate<String> checkIfStartsWithLetter(String letter) {
        return name -> name.startsWith(letter);
    }

    // Metoda generyczna <T> filtrująca listę przy pomocy przekazanego predykatu.
    // condition.test(item) wywołuje jedyną metodę abstrakcyjną Predicate<T>.
    public static <T> List<T> filterList(List<T> input, Predicate<T> condition) {
        List<T> result = new ArrayList<>();
        for (T item : input) {
            if (condition.test(item)) {  // wywołanie Predicate
                result.add(item);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        List<String> names = List.of("Anna", "Jan", "Alicja", "Piotr", "Andrzej");

        // Predicate 1: imię zaczyna się na 'A'
        Predicate<String> startWithA = name -> name.startsWith("A");

        // Predicate 2: imię dłuższe niż 4 litery
        Predicate<String> isLongerThan = name -> name.length() > 4;

        // Kompozycja AND – oba warunki muszą być spełnione jednocześnie
        Predicate<String> isLongerAndStartWith = startWithA.and(isLongerThan);

        // Negacja OR – imię nie spełnia ŻADNEGO z warunków.
        // or() zwraca true jeśli choć jeden warunek jest spełniony,
        // negate() odwraca wynik – zostają tylko te, które nie spełniają żadnego.
        Predicate<String> neitherCondition = startWithA.or(isLongerThan).negate();

        // Predicate z metody fabrykującej – dla dynamicznie podanej litery
        String letter = "J";
        Predicate<String> startWithLetter = checkIfStartsWithLetter(letter);

        System.out.println("Starts with A:    " + filterList(names, startWithA));
        System.out.println("Longer than 4:    " + filterList(names, isLongerThan));
        System.out.println("Both conditions:  " + filterList(names, isLongerAndStartWith));
        System.out.println("Neither:          " + filterList(names, neitherCondition));
        System.out.println("Starts with J:    " + filterList(names, startWithLetter));
    }
}
