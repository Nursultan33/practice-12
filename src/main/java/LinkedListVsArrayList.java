import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class LinkedListVsArrayList {
    static int SIZE = 100000;

    public static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        long startTime = System.nanoTime();
        insert(arrayList);
        long endTime = System.nanoTime();
        System.out.println("Время на работу ArrayList: " + (endTime - startTime));

        long startTime1 = System.nanoTime();
        insert(linkedList);
        long endTime1 = System.nanoTime();
        System.out.println("Время на работу LinkedList: " + (endTime1 - startTime1));
    }

    static void insert(List<Integer> list) {
        for (int i = 0; i < SIZE; i++) {
            if (i == 0) {
                list.add(i);
            }
            list.add(0, i); // Элементы добавляются в начало листа. И как видно Linked делает это намного быстрее чем Array.
        }
    }

    /* LinkedList - вставка в начало
    ArrayList - все остальное
    */

}
