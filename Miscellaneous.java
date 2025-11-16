//Using this interface to keep all the common data structures between classes here.

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public interface Miscellaneous {
    //using defining Scanner class to not keep on redeclaring later and cause confusion.
    public Scanner sc = new Scanner(System.in);

    //using the ArrayList collection to store the student record
    public ArrayList<Student> list = new ArrayList<>();

    //As each ID is unique, I'll use a hashmap to make sure of that using the map.putIfAbsent() method.
    public HashMap<Integer, Integer> map = new HashMap<>();
    
}
