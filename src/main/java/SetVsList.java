import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;

public class SetVsList {
    static int SIZE = 100000;

    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        HashSet<Integer> hashSet = new HashSet<>();

        long startTime = System.nanoTime();
        insert(arrayList);
        long endTime = System.nanoTime();
        System.out.println("Время для ArrayList: " + (endTime - startTime));

        long startTime1 = System.nanoTime();
        insert(hashSet);
        long endTime1 = System.nanoTime();
        System.out.println("Время для HashSet: " + (endTime1 - startTime1));

        long startTime2 = System.nanoTime();
        search(arrayList);
        long endTime2 = System.nanoTime();
        System.out.println("Время для ArrayList: " + (endTime2 - startTime2));

        long startTime3 = System.nanoTime();
        search(hashSet);
        long endTime3 = System.nanoTime();
        System.out.println("Время для HashSet: " + (endTime3 - startTime3));
    }

    static void insert(Collection<Integer> list) {
        for (int i = 0; i < SIZE; i++) {
            list.add(i);
        }
    }

    static void search(Collection<Integer> list) {
        for (int i = 0; i < SIZE; i++) {
            list.contains(i);
        }
    }

    /*
    List - хранение с соблюдением порядка;
    Set - проверка, иногда хранение;
    Map - хранение с доступом по ключу.
     */

}
