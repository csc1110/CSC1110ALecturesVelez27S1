/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 11/19/2026
 */
package week12;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class EqualsExample {
    static void main() {
        ArrayList<Person> people = new ArrayList<>();
        people.add(new Person("Sam", 24));
        people.add(new Person("Alex", 30));
        people.add(new Person("Sam", 18));
        Person target1 = new Person("Sam", 18);
        Person target2 = new Person("Sam", 18);
        people.add(target2);

        Collections.shuffle(people);

        System.out.println("Is target 1 in people "+
                people.contains(target1));
        System.out.println("Index of the first target is "+
                people.indexOf(target1));

        for (int i = 0; i < people.size(); i++) {
            if (people.get(i).equals(target2)){
                System.out.println("Found " + people.get(i) + " at index " + i);
            }
        }


//        Person target2 = new Person("Sam", 18);
//        people.add(target2);

//        for (int i = 0; i < people.size(); i++) {
//            if (people.get(i).getName().equals(target1.getName()) &&
//                    people.get(i).getAge() == target1.getAge()) {
//                System.out.println("Found " + people.get(i) + " at index " + i);
//            }
//        }



    }
}
