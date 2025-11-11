package istad.collection.programing;

import java.util.ArrayList;
import java.util.List;

public class ArrayListDemo {
    static void main() {
        List<Integer> num = new ArrayList<>();
        num.add(100);
        num.add(200);
        num.add(300);
        num.add(400);


        // update values of elements
        num.set(2,500);
        num.add(3,1000);

        // to remove by index
//        num.remove(1);
        // Remove by elements
//        num.remove(Integer.valueOf(300));

        // RemoveIf To remove Duplicate elements or values
//        num.removeIf(integer -> integer.equals(300));

        System.out.println("Getting Value by index: " + num.get(2));

//        for(int i = 0 ; i < num.size() ; i++) {
//            System.out.println("Using For loop to print all elements: " +  num.get(i));
//        }
        for (Integer integer : num) {
            System.out.println("Using For enhanced or for each to print all elements: " + integer);
        }
    }
}
