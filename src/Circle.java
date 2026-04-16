import java.math.BigDecimal;
import java.math.RoundingMode;

public class Circle extends Shape{
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double calculateArea() {
        double result = Math.PI * (radius * radius);
        BigDecimal bd = new BigDecimal(result);
        bd = bd.setScale(2 , RoundingMode.HALF_UP);
        return bd.doubleValue();
    }

    @Override
    public double calculateCircumference() {
        double result =  (2 * Math.PI * radius);
        BigDecimal bd = new BigDecimal(result);
        // bigDecimal class provides operation on double numbers like rounding comparison etc.
        // also gives the programmer rounding control of the decimals numbers
        bd = bd.setScale(2 , RoundingMode.HALF_UP);
        return bd.doubleValue();

    }

    @Override
    public String toString() {
        return "Radius: " + getRadius() + " Area: " + calculateArea() + " Circumference: " + calculateCircumference() ;
    }
}
