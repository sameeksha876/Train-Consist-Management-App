import main.Bogie;
import main.InvalidCapacityException;

import java.util.*;

public class TrainConsistApp {

    public static void main(String[] args) throws InvalidCapacityException{

        System.out.println("=== Train Consist Management App ===");

        // UC2 Passenger bogies
        List<String> passengerBogies = new ArrayList<>();

        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("Passenger bogies after addition:");
        System.out.println(passengerBogies);

        passengerBogies.remove("AC Chair");

        System.out.println("After removing AC Chair:");
        System.out.println(passengerBogies);

        if(passengerBogies.contains("Sleeper")){
            System.out.println("Sleeper bogie exists.");
        }

        // UC3 Unique bogie IDs
        Set<String> bogieIDs = new HashSet<>();

        bogieIDs.add("BG101");
        bogieIDs.add("BG102");
        bogieIDs.add("BG101"); // duplicate
        bogieIDs.add("BG103");

        System.out.println("Unique main.Bogie IDs:");
        System.out.println(bogieIDs);

        // UC4 Ordered Train Consist
        LinkedList<String> trainConsist = new LinkedList<>();

        trainConsist.add("Engine");
        trainConsist.add("Sleeper");
        trainConsist.add("AC");
        trainConsist.add("Cargo");
        trainConsist.add("Guard");

        trainConsist.add(2,"Pantry Car");

        trainConsist.removeFirst();
        trainConsist.removeLast();

        System.out.println("Final ordered train consist:");
        System.out.println(trainConsist);

        // UC5 Train formation with LinkedHashSet
        LinkedHashSet<String> formation = new LinkedHashSet<>();

        formation.add("Engine");
        formation.add("Sleeper");
        formation.add("Cargo");
        formation.add("Guard");
        formation.add("Sleeper"); // duplicate

        System.out.println("Train formation (insertion order preserved):");
        System.out.println(formation);

        // UC6 main.Bogie capacity mapping
        HashMap<String,Integer> bogieCapacity = new HashMap<>();

        bogieCapacity.put("Sleeper",72);
        bogieCapacity.put("AC Chair",54);
        bogieCapacity.put("First Class",24);

        System.out.println("main.Bogie capacity details:");

        for(Map.Entry<String,Integer> entry : bogieCapacity.entrySet()){
            System.out.println(entry.getKey()+" -> "+entry.getValue());
        }

        // UC7 Sorting bogies by capacity
        List<Bogie> bogieList = new ArrayList<>();

        bogieList.add(new Bogie("Sleeper",72));
        bogieList.add(new Bogie("AC Chair",54));
        bogieList.add(new Bogie("First Class",24));

        bogieList.sort(Comparator.comparingInt(b -> b.capacity));

        System.out.println("Bogies sorted by capacity:");

        for(Bogie b : bogieList){
            System.out.println(b);
        }

    }
}