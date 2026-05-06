import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Interfaces Funcionales");
            System.out.println("2 - Streams básicos");
            System.out.println("3 - Transformaciones");
            System.out.println("4 - Operaciones finales");
            System.out.println("5 - Ejemplos extra");
            System.out.println("0 - Salir");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> interfacesFuncionales();
                case 2 -> streamsBasicos();
                case 3 -> transformaciones();
                case 4 -> operacionesFinales();
                case 5 -> ejemplosExtra();
            }

        } while (opcion != 0);
    }

    static void interfacesFuncionales() {
        System.out.println("\n--- Interfaces Funcionales ---");

        Predicate<Integer> esPar = n -> n % 2 == 0;
        System.out.println("¿4 es par? " + esPar.test(4));

        Function<String, Integer> longitud = s -> s.length();
        System.out.println("Longitud de 'Hola': " + longitud.apply("Hola"));

        Consumer<Integer> imprimir = n -> System.out.println("Numero: " + n);
        imprimir.accept(10);

        Supplier<Double> random = () -> Math.random();
        System.out.println("Random: " + random.get());
    }

    static void streamsBasicos() {
        System.out.println("\n--- Streams básicos ---");

        long count = Stream.of(2, 5, 3, 3, 6, 2, 4)
                .distinct()
                .skip(1)
                .limit(3)
                .count();

        System.out.println("Cantidad final: " + count);

        System.out.println("Mayores a 3:");
        long c = Stream.of(1, 2, 3, 4, 5, 6)
                .filter(n -> n > 3)
                .peek(System.out::println)
                .count();

        System.out.println("Total: " + c);
    }

    static void transformaciones() {
        System.out.println("\n--- Transformaciones ---");

        List<String> nombres = List.of("Juan", "Maria", "Ana");

        nombres.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        int suma = nombres.stream()
                .mapToInt(String::length)
                .sum();

        System.out.println("Suma de letras: " + suma);

        List<List<String>> lista = List.of(
                List.of("Juan", "Pedro"),
                List.of("Ana", "Luis")
        );

        long total = lista.stream()
                .flatMap(List::stream)
                .filter(s -> s.length() > 4)
                .count();

        System.out.println("Nombres > 4 letras: " + total);
    }

    static void operacionesFinales() {
        System.out.println("\n--- Operaciones finales ---");

        boolean any = Stream.of(2, 5, 7).anyMatch(n -> n > 5);
        System.out.println("Alguno > 5: " + any);

        Optional<Integer> primeroPar = Stream.of(1, 3, 4, 6)
                .filter(n -> n % 2 == 0)
                .findFirst();

        primeroPar.ifPresent(n -> System.out.println("Primer par: " + n));

        Optional<Integer> suma = Stream.of(1, 2, 3, 4)
                .reduce((a, b) -> a + b);

        System.out.println("Suma total: " + suma.get());
    }

    static void ejemplosExtra() {
        System.out.println("\n--- Ejemplo Comparator ---");

        List<String> lista = new ArrayList<>(List.of("Hola", "Java", "Programacion"));

        lista.sort((a, b) -> a.length() - b.length());

        lista.forEach(System.out::println);
    }
}
