import java.util.LinkedList;

public class SingleLinkedList {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        
        // Part a: Insert all numbers and display
        int[] numbers = {43, 5, 9, 42, 6, 11, 41, 7, 13, 100, 12, 70, 24, 40, 36, 16, 35, 14, 30, 25};
        for (int num : numbers) {
            list.add(num);
        }
        System.out.println("Original List: " + list);
        
        // Part b: Insert 60 after 24
        int index24 = list.indexOf(24);
        if (index24 != -1) {
            list.add(index24 + 1, 60);
        }
        System.out.println("After inserting 60 after 24: " + list);
        
        // Part c: Delete 35
        list.removeFirstOccurrence(35);
        System.out.println("After deleting 35: " + list);
    }
}