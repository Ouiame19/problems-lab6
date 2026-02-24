package problem4;

import java.util.*;

public class ListPerformanceComparison {

    private static final int SIZE = 100_000;
    private static final int OPERATIONS = 10_000;

    public static void main(String[] args) {

        List<Integer> arrayList  = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        System.out.println("=== Performance Comparison: ArrayList vs LinkedList ===\n");

        System.out.println("---- Populating both lists with " + SIZE + " elements ----");
        for (int i = 0; i < SIZE; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }
        System.out.println("Done.\n");

        System.out.println("---- Random Insertions/Deletions in the Middle ----");
        testRandomInsertDelete(arrayList,  "ArrayList ");
        testRandomInsertDelete(linkedList, "LinkedList");

        System.out.println("\n---- Sequential Insertions/Deletions at Beginning and End ----");
        testSequentialInsertDelete(arrayList,  "ArrayList ");
        testSequentialInsertDelete(linkedList, "LinkedList");

        System.out.println("\n---- Random Access (get) ----");
        testRandomAccess(arrayList,  "ArrayList ");
        testRandomAccess(linkedList, "LinkedList");

        System.out.println("\n=== Done ===");
    }

    private static void testRandomInsertDelete(List<Integer> list, String name) {
        Random random = new Random();
        long start = System.nanoTime();

        for (int i = 0; i < OPERATIONS; i++) {
            int index = random.nextInt(list.size());
            list.add(index, random.nextInt(10_000));

            index = random.nextInt(list.size());
            list.remove(index);
        }

        long end = System.nanoTime();
        System.out.printf("  %s - Random insert/delete (%d ops each): %.3f ms%n",
                name, OPERATIONS, (end - start) / 1_000_000.0);
    }

    private static void testSequentialInsertDelete(List<Integer> list, String name) {
        long start = System.nanoTime();

        if (list instanceof LinkedList) {
            LinkedList<Integer> linked = (LinkedList<Integer>) list;
            for (int i = 0; i < OPERATIONS; i++) {
                linked.addFirst(i);
                linked.addLast(i);
            }
            for (int i = 0; i < OPERATIONS; i++) {
                linked.removeFirst();
                linked.removeLast();
            }
        } else {
            for (int i = 0; i < OPERATIONS; i++) {
                list.add(0, i);
                list.add(i);
            }
            for (int i = 0; i < OPERATIONS; i++) {
                list.remove(0);
                list.remove(list.size() - 1);
            }
        }

        long end = System.nanoTime();
        System.out.printf("  %s - Sequential insert/delete start/end (%d ops each): %.3f ms%n",
                name, OPERATIONS, (end - start) / 1_000_000.0);
    }

    private static void testRandomAccess(List<Integer> list, String name) {
        Random random = new Random();
        long start = System.nanoTime();

        long sum = 0;
        for (int i = 0; i < OPERATIONS; i++) {
            int index = random.nextInt(list.size());
            sum += list.get(index);
        }

        long end = System.nanoTime();
        System.out.printf("  %s - Random access get (%d ops, sum=%d): %.3f ms%n",
                name, OPERATIONS, sum, (end - start) / 1_000_000.0);
    }
}