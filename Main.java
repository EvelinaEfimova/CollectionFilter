public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3, 4, 5};

        Integer[] doubled = CollectionUtils.filter(numbers, (Integer o) -> o * 2);

        System.out.print("Числа: ");
        for (int n : doubled) {
            System.out.print(n + " ");
        }
        System.out.println();

        String[] words = {"hello", "java", "junior"};

        String[] uppercased = CollectionUtils.filter(words, String::toUpperCase);

        System.out.print("Строки: ");
        for (String s : uppercased) {
            System.out.print(s + " ");
        }
    }
}
