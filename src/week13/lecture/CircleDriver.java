/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 11/23/2026
 */
package week13.lecture;

import week13.lecture.Circle;

public class CircleDriver {
    private static Circle makeCircle(int radius) {
        return new Circle(radius);
    }
    static void main()  {
        Circle c1 = makeCircle(-5);
        System.out.println("Circle circumference ");
        System.out.println(c1.circumference());
    }
}
