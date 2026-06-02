package com.demo.selflearning;

@FunctionalInterface
interface Greeting {
    void sayHello();
}

public class Q8_Functional_Interface {

    public static void main(String[] args) {

        
        Greeting g1 = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("ThankYou from Anonymous Class");
            }
        };

        g1.sayHello();

        
        Greeting g2 = () -> {
            System.out.println("ThankYou from Lambda Expression");
        };

        g2.sayHello();
    }
}
