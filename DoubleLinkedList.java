import java.util.LinkedList;

public class DoublyLinkedList {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        
        // Part a: Insert all numbers and display
        int[] numbers = {77, 208, 94, 46, 39, 92, 117, 52, 60, 104, 184, 351};
        for (int num : numbers) {
            list.add(num);
        }
        System.out.println("Original List: " + list);
        
        // Part b: Insert 13 after 60
        int index60 = list.indexOf(60);
        if (index60 != -1) {
            list.add(index60 + 1, 13);
        }
        System.out.println("After inserting 13 after 60: " + list);
        
        // Part c: Delete 46
        list.removeFirstOccurrence(46);
        System.out.println("After deleting 46: " + list);
    }
}