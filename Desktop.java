//Desktop computer: adds GPU type

// Cam Rieger - the classes now implement the empty device interface, which allows them to 
// 				be added to the same arrayList
public class Desktop implements device{
    // Estefano: Uses an instance of the superclass instead of inheritance.
    private final Computer computer;
    String GPUType = null;

    // Constructor
    // Estefano: When creating a Laptop class object, initializes a new object of
    // the superclass.
    public Desktop(String CPU, String RAM, String disk, String GPUType) {
        this.computer = new Computer();
        // Inherited from Computer superclass
        computer.CPU = CPU;
        computer.RAM = RAM;
        computer.disk = disk;

        // Only in Desktop subclass
        this.GPUType = GPUType;
    }

    // Cam Rieger - Remove setters to make class immutable
//    // Setter
//    public void setGPUType(String GPUType) {
//        this.GPUType = GPUType;
//    }

    // Getter
    public String getGPUType() {
        return this.GPUType;
    }

    // Return formatted version of data
    public String toString() {
        return "Type:Desktop\tCPU:" + computer.CPU + "\tRAM:" + computer.RAM + "\tDisk:" + computer.disk + "\tGPU:"
                + this.GPUType;
    }

}