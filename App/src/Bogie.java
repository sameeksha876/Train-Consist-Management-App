public class Bogie {

    String name;
    int capacity;

    Bogie(String name,int capacity){
        this.name=name;
        this.capacity=capacity;
    }

    public String toString(){
        return name+" : "+capacity;
    }
}