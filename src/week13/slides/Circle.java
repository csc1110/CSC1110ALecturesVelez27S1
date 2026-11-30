/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 11/23/2026
 */
package week13.slides;

public class Circle {
    private double radius;

    public Circle(double radius) throws Exception{
        if(radius < 0){
            throw new IllegalArgumentException("ERROR!!! Invalid radius!: "+radius);
        }
        this.radius = radius;
    }
    public double circumference(){
        return 2 * radius * Math.PI;
    }
}
