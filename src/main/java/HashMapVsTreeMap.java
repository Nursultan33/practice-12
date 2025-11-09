import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class HashMapVsTreeMap {
    static int SIZE = 100000;

    public static void main(String[] args) {
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        HashMap<Integer, Integer> hashMap = new HashMap<>();

        long startTime = System.nanoTime();
        fill(treeMap);
        long endTime = System.nanoTime();
        System.out.println("Время для TreeMap: " + (endTime - startTime));

        long startTime1 = System.nanoTime();
        fill(hashMap);
        long endTime1 = System.nanoTime();
        System.out.println("Время для HashMap: " + (endTime1 - startTime1));

        long startTime2 = System.nanoTime();
        search(treeMap);
        long endTime2 = System.nanoTime();
        System.out.println("Время для TreeMap: " + (endTime2 - startTime2));

        long startTime3 = System.nanoTime();
        search(hashMap);
        long endTime3 = System.nanoTime();
        System.out.println("Время для HashMap: " + (endTime3 - startTime3));
    }

    static void fill(Map<Integer, Integer> map) {
        for (int i = 0; i < SIZE; i++) {
            map.put(i, i);
        }
    }

    static void search(Map<Integer, Integer> map) {
        for (int i = 0; i < SIZE; i++) {
            map.get(i);
        }
    }

    /*
    HashMap, HashSet - поиск по ключу;
    TreeMap, TreeSet - навигация.
    */
}
