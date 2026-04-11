package main;

public class Bogie {

    public String name;
    public int capacity;

    public Bogie(String name,int capacity){
        this.name=name;
        this.capacity=capacity;
    }

    public String toString(){
        return name+" : "+capacity;
    }
}