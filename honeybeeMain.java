package honeybee.application;

import honeybee.model.*;

public class HoneyBeeMain {
    public static void main(String[] args) {

        System.out.println("--------------------------------------------");
        System.out.println("Some honeybees");
        System.out.println("--------------------------------------------");

        HoneyBee bee1 = new Queen("Mellifera");
        HoneyBee bee2 = new HoneyBee("Maya");
        HoneyBee bee3 = new Worker("Marguerite");
        HoneyBee bee4 = new Worker("Propolis");
        HoneyBee bee5 = new HoneyBee("Willy");
        HoneyBee bee6 = new Drone("Didier");

    
        System.out.println(bee1.getName() + " " + bee1.doYourJob());

        System.out.println(bee2.getName() + " " + bee2.doYourJob());
        System.out.println(bee3.getName() + " " + bee3.doYourJob());
        System.out.println(bee4.getName() + " " + bee4.doYourJob());
        System.out.println(bee5.getName() + " " + bee5.doYourJob());
        System.out.println(bee6.getName() + " " + bee6.doYourJob());

        System.out.println("--------------------------------------------");

    
        System.out.println(bee1.fly());
        System.out.println(bee2.fly());
        System.out.println(bee3.fly());
        System.out.println(bee4.fly());
        System.out.println(bee5.fly());
        System.out.println(bee6.fly());
    }
}