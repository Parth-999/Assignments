package com.demo.selflearning;


class Animal {
 void eat() {
     System.out.println("Animal is eating");
 }
}


class Dog extends Animal {
 void bark() {
     System.out.println("Dog is barking");
 }
}


class Puppy extends Dog {
 void weep() {
     System.out.println("Puppy is weeping");
 }
}


class Cat extends Animal {
 void meow() {
     System.out.println("Cat is meowing");
 }
}


interface Y {
 void show();
}

interface Z {
 void display();
}

class Test implements Y, Z {

 public void show() {
     System.out.println("Method from Interface Y");
 }

 public void display() {
     System.out.println("Method from Interface Z");
 }
}

public class Q7_Inheritance_Types {

 public static void main(String[] args) {

     System.out.println("=== Single Inheritance ===");
     Dog d = new Dog();
     d.eat();
     d.bark();

     System.out.println("\n=== Multilevel Inheritance ===");
     Puppy p = new Puppy();
     p.eat();
     p.bark();
     p.weep();

     System.out.println("\n=== Hierarchical Inheritance ===");
     Cat c = new Cat();
     c.eat();
     c.meow();

     System.out.println("\n=== Multiple Inheritance using Interfaces ===");
     Test t = new Test();
     t.show();
     t.display();
 }
}
