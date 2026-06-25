class Computer {
    private String processor;
    private int ram;
    private int storage;

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public void setStorage(int storage) {
        this.storage = storage;
    }

    public void showDetails() {
        System.out.println("Processor: " + processor);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
    }
}

class ComputerBuilder {
    private Computer computer;

    public ComputerBuilder() {
        computer = new Computer();
    }

    public ComputerBuilder setProcessor(String processor) {
        computer.setProcessor(processor);
        return this;
    }

    public ComputerBuilder setRam(int ram) {
        computer.setRam(ram);
        return this;
    }

    public ComputerBuilder setStorage(int storage) {
        computer.setStorage(storage);
        return this;
    }

    public Computer build() {
        return computer;
    }
}

public class BuilderPatternExample {
    public static void main(String[] args) {
        Computer pc = new ComputerBuilder()
                .setProcessor("Intel i7")
                .setRam(16)
                .setStorage(512)
                .build();

        pc.showDetails();
    }
}java BuilderPatternExample
