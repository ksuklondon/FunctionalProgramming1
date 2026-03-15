import java.util.function.Supplier;
import java.util.List;
import java.util.ArrayList;
import java.util.UUID;

public class SupplierExercise {

    // Metoda generyczna <T> tworząca listę X elementów.
    // Za każdą iteracją wywołuje generator.get() – jedyną metodę abstrakcyjną Supplier<T>.
    public static <T> List<T> generateList(Integer numberOfItems, Supplier<T> generator) {
        List<T> result = new ArrayList<>();
        for (int i = 0; i < numberOfItems; i++) {
            result.add(generator.get());  // wywołanie Supplier
        }
        return result;
    }

    public static void main(String[] args) {

        // Supplier 1: losowa liczba Double z zakresu 0–100
        Supplier<Double> generateRandomNumber = () -> Math.random() * 100;

        // Supplier 2: losowy 5-znakowy String złożony z małych liter
        Supplier<String> generateRandomString = () -> {
            String chars = "abcdefghijklmnopqrstuvwxyz";
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 5; i++) {
                // losuje indeks z zakresu 0–25 i pobiera odpowiedni znak
                sb.append(chars.charAt((int)(Math.random() * chars.length())));
            }
            return sb.toString();
        };

        // Supplier 3: UUID – Universally Unique Identifier
        // Referencja do metody zamiast lambdy: () -> UUID.randomUUID()
        Supplier<UUID> generateUUID = UUID::randomUUID;

        List<Double> randomNumbers = generateList(5, generateRandomNumber);
        List<String> randomStrings = generateList(5, generateRandomString);
        List<UUID>   uuids         = generateList(5, generateUUID);

        System.out.println("Random numbers: " + randomNumbers);
        System.out.println("Random strings: " + randomStrings);
        System.out.println("UUIDs:          " + uuids);
    }
}