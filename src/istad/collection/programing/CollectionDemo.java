package istad.collection.programing;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class CollectionDemo {
    static void main() {
        // Using ArrayList class
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(100);
        numbers.add(200);


        // using List interface to create class ArrList
        List<String> words = new ArrayList<>();
        words.add("Apple");

        System.out.println("Number : " + numbers);
        System.out.println("Words : " + words);
    }
}
