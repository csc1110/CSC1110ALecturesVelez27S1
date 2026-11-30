/*
 * Course: Class - Section
 * Semester Year
 * Assignment # - Assignment Name
 * Name: Your Name
 * Created: 11/23/2026
 */
package week13.slides;

public class CircleDriver {
    private static Circle makeCircle(int radius) throws Exception{
        return new Circle(radius);
    }
    static void main() throws Exception {
        Circle c1 = makeCircle(-5);
        System.out.println("Circumference of Circle is "+c1.circumference());
    }
}

///**
// * Parses passed in String as a whole number.
// * @param num String to be turned into an int
// * @return int of the passed-in String
// */
//private static int parseInt(String num){
//    int ret = 0;
//    int place = num.length() - 1;
//    String digits = "0123456789";
//    for(int i = 0; i< num.length(); i++){
//        if(!digits.contains(String.valueOf(num.charAt(i)))){
//            System.out.println("Not a digit: "+num.charAt(i));
//        }
//        int numericValue = num.charAt(i) - '0';
//        ret += (int) (numericValue * Math.pow(10, place));
//        place -= 1;
//    }
//    return ret;
//}
