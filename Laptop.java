//Laptop computer: adds screen size to other Computer info

// Cam Rieger - the classes now implement the empty device interface, which allows them to 
// 				be added to the same arrayList
public class Laptop implements device{
    // Estefano: Uses an instance of the superclass instead of inheritance.
    private final Computer computer;
    String screenSize = null;

    // Constructors
    // Estefano: When creating a Laptop class object, initializes a new object of
    // the superclass.
    public Laptop(String CPU, String RAM, String disk, String screenSize) {
        this.computer = new Computer();
        // Estefano: Reuses fields on the computer class.
        computer.CPU = CPU;
        computer.RAM = RAM;
        computer.disk = disk;

        // Only in Laptop subclass
        this.screenSize = screenSize;
    }
    // Cam Rieger - Remove setters to make class immutable
//    // Setter
//    public void setScreenSize(String screenSize) {
//        this.screenSize = screenSize;
//    }

    // Getter
    public String getScreenSize() {
        return this.screenSize;
    }

    // Return formatted version of data
    public String toString() {
        return "Type:Laptop\tCPU:" + computer.CPU + "\tRAM:" + computer.RAM + "\tDisk:" + computer.disk + "\tScreen:"
                + this.screenSize;
    }

}