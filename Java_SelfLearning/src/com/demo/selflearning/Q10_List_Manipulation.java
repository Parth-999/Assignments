package com.demo.selflearning;

import java.util.ArrayList;
import java.util.Collections;

public class Q10_List_Manipulation {

    public static void main(String[] args) {

        
        ArrayList<Integer> list = new ArrayList<>();

        
        list.add(11);
        list.add(22);
        list.add(88);
        list.add(99);
        list.add(44);

        System.out.println("List after insertion:");
        System.out.println(list);

        
        list.remove(Integer.valueOf(22));
        System.out.println("\nList after deleting 22:");
        System.out.println(list);

        
        int searchElement = 44;
        if (list.contains(searchElement)) {
            System.out.println("\n" + searchElement + " found in the list.");
        } else {
            System.out.println("\n" + searchElement + " not found in the list.");
        }

        
        System.out.println("\nIterating through list:");
        for (Integer num : list) {
            System.out.println(num);
        }

       
        Collections.sort(list);
        System.out.println("\nList after sorting:");
        System.out.println(list);
    }
}
