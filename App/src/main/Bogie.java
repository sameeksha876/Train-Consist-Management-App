package main;

public class Bogie {

    public String name;
    public int capacity;

    public Bogie(String name, int capacity) throws InvalidCapacityException {

        if (capacity <= 0) {
            throw new InvalidCapacityException("Capacity must be greater than zero");
        }

        this.name = name;
        this.capacity = capacity;
    }

    public String toString() {
        return name + " : " + capacity;
    }
}