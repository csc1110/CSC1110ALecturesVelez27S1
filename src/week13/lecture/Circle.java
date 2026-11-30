/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 11/23/2026
 */
package week13.lecture;

public class Circle {
    private double radius;

    public Circle(double radius) throws IllegalArgumentException{
        if(radius < 0){
            //System.out.println("Error!!!Radius is invalid: "+radius);
            throw new IllegalArgumentException("Error!!!Radius is invalid: "+radius);
        }
        this.radius = radius;
    }
    public double circumference(){
        return 2 * radius * Math.PI;
    }
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }
}
