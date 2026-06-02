package com.demo.selflearning;

import java.util.ArrayList;
import java.util.List;

class Q18_Animal {
    void show() {
        System.out.println("Animal");
    }
}

class Q18_Dog extends Q18_Animal {
    void bark() {
        System.out.println("Dog");
    }
}

public class Q18_Generic_Assignment {

   
    public static void displayExtends(List<? extends Q18_Animal> list) {
        System.out.println("Using ? extends Animal");
        for (Q18_Animal a : list) {
            a.show();
        }
    }

    
    public static void displaySuper(List<? super Q18_Dog> list) {
        System.out.println("\nUsing ? super Dog");
        list.add(new Q18_Dog()); // Allowed
        System.out.println("Dog object added successfully.");
    }

   
    public static void displayAny(List<?> list) {
        System.out.println("\nUsing ?");
        for (Object obj : list) {
            System.out.println(obj);
        }
    }

    public static void main(String[] args) {

        List<Q18_Dog> dogList = new ArrayList<>();
        dogList.add(new Q18_Dog());

        List<Q18_Animal> animalList = new ArrayList<>();
        animalList.add(new Q18_Animal());

        List<String> stringList = new ArrayList<>();
        stringList.add("Java");
        stringList.add("Generics");

     
        displayExtends(dogList);

      
        displaySuper(animalList);

      
        displayAny(stringList);
    }
}
