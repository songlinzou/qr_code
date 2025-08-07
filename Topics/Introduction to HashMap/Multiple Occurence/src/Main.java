import java.util.*;

class Main {
    private static void printMostFrequentWord(String[] words) {
        HashMap<String, Integer> map = new HashMap<>();
        List.of(words).forEach(word -> map.put(word, map.getOrDefault(word, 0) + 1));
        Map.Entry pair = map.entrySet().stream().max(
                Comparator.comparing(Map.Entry::getValue)).get();
        System.out.println(pair.getKey() + " " + pair.getValue());
    }

    // don't change the code below
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] words = scanner.nextLine().split(" ");
        printMostFrequentWord(words);
    }
}