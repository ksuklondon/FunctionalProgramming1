import java.util.function.Consumer;
import java.util.List;

public class ConsumerExercise {

    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Consumer 1: wyświetla liczbę
        // accept() to jedyna metoda abstrakcyjna Consumer<T> – nie zwraca wartości (void)
        Consumer<Integer> display = n -> System.out.println(n);

        // Consumer 2: wyświetla kwadrat liczby
        Consumer<Integer> numberSquareDisplay = n -> System.out.println(n * n);

        // Consumer 3: wyświetla w formacie "Value: X"
        Consumer<Integer> keyValueDisplay = n -> System.out.println("Value: " + n);

        // andThen łączy dwa konsumery sekwencyjnie – dla każdej liczby
        // najpierw wykonuje display.accept(n), potem keyValueDisplay.accept(n)
        Consumer<Integer> combinedConsumer = display.andThen(keyValueDisplay);

        // forEach wywołuje consumer.accept() dla każdego elementu listy
        System.out.println("--- Każda liczba ---");
        numbers.forEach(display);

        System.out.println("--- Kwadrat każdej liczby ---");
        numbers.forEach(numberSquareDisplay);

        System.out.println("--- Value: X ---");
        numbers.forEach(keyValueDisplay);

        System.out.println("--- Combined consumer ---");
        numbers.forEach(combinedConsumer);
    }
}