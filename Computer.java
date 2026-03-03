//Computer class: manages computer CPU, RAM and Disk information

// Cam Rieger - the classes now implement the empty device interface, which allows them to 
// 				be added to the same arrayList
public class Computer implements device{
    String CPU=null;
    String RAM=null;
    String disk=null;

    //Constructors
    public Computer() {} //No-arg contructor

    public Computer(String CPU, String RAM, String disk) {
        this.CPU=CPU;
        this.RAM=RAM;
        this.disk=disk;
    }

    // Cam Rieger - Remove setters to make class immutable
//    //Setters
//    public void setCPU(String CPU) {
//        this.CPU=CPU;
//    }
//
//    public void setRAM(String RAM) {
//        this.RAM=RAM;
//    }
//
//    public void setDisk(String disk) {
//        this.disk=disk;
//    }

    //Getters
    public String getCPU() {
        return this.CPU;
    }

    public String getRAM() {
        return this.RAM;
    }

    public String getDisk() {
        return this.disk;
    }


}