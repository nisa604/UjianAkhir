// Parent class
abstract class Vehicle {
    private String brand;
    private int year;
    
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }
    
    public String getBrand() {
        return brand;
    }
    
    public int getYear() {
        return year;
    }
    
    public abstract void displayInfo();
}

// Child class Car
class Car extends Vehicle {
    private int seatCount;
    
    public Car(String brand, int year, int seatCount) {
        super(brand, year);
        this.seatCount = seatCount;
    }
    
    @Override
    public void displayInfo() {
        System.out.printf("Mobil: %s | Tahun: %d | Jumlah Kursi: %d\n", 
                         getBrand(), getYear(), seatCount);
    }
}

// Child class Motorcycle
class Motorcycle extends Vehicle {
    private boolean hasSidecar;
    
    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }
    
    @Override
    public void displayInfo() {
        String sidecarInfo = hasSidecar ? "dengan Sidecar" : "tanpa Sidecar";
        System.out.printf("Motor: %s | Tahun: %d | %s\n", 
                         getBrand(), getYear(), sidecarInfo);
    }
}

// Main class
public class oop {
    public static void main(String[] args) {
        Vehicle car = new Car("Toyota", 2020, 5);
        Vehicle motorcycle = new Motorcycle("Honda", 2018, false);
        
        car.displayInfo();
        motorcycle.displayInfo();
    }
}