import java.util.ArrayList;
import java.util.LinkedList;

class HashTable {
    private ArrayList<LinkedList<String>> table;
    private int size;
    
    public HashTable(int size) {
        this.size = size;
        table = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            table.add(new LinkedList<>());
        }
    }
    
    private int hashFunction(String key) {
        int sum = 0;
        for (char c : key.toCharArray()) {
            sum += (int) c;
        }
        return sum % size;
    }
    
    public void insert(String key) {
        int index = hashFunction(key);
        table.get(index).add(key);
    }
    
    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(i + ": ");
            for (String item : table.get(i)) {
                System.out.print(item + " → ");
            }
            System.out.println();
        }
    }
}

public class Hash {
    public static void main(String[] args) {
        HashTable ht = new HashTable(7);
        String[] vehicles = {"Motor", "Mobil", "Bus", "Truk", "Kereta", "Sepeda", "Kapal"};
        
        for (String vehicle : vehicles) {
            ht.insert(vehicle);
        }
        
        System.out.println("Hash Table with Chaining:");
        ht.display();
    }
}