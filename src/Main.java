public class Main {
    public static void main(String[] args){

        System.out.println("-------------Circle Testing-------------");
        //creating two instance of circle
        Circle c1 = new Circle(9);
        Circle c2 = new Circle(11);

        System.out.println(c1);
        System.out.println(c2);

        //testing setters and getters
        c1.setRadius(67);
        System.out.println("getRadius: " + c1.getRadius());

        //testing calculate area and circumference
        System.out.println("Calculating Area: " + c2.calculateArea());

        System.out.println("Calculating Circumference: " + c2.calculateCircumference());


        System.out.println("-------------Rectangle Testing-------------");
        //creating two instance
        Rectangle rect1 = new Rectangle(7, 4);
        Rectangle rect2 = new Rectangle(6, 7);

        System.out.println(rect1);
        System.out.println(rect2);

        //testing setters and getters
        rect1.setHeight(5);
        rect1.setWidth(7);
        System.out.println("getHeight: " + rect1.getHeight());
        System.out.println("getWidth: " + rect1.getWidth());

        //testing calculate area and perimeter
        System.out.println("Calculating Area: " + rect2.calculateArea());
        System.out.println("Calculating Perimeter: " + rect2.calculateCircumference());

        System.out.println("-------------Triangle Testing-------------");
        //creating two instance
        Triangle t1 = new Triangle(9, 9);
        Triangle t2 = new Triangle(6,7);

        System.out.println(t1);
        System.out.println(t2);

        //testing setters and getters
        t1.setHeight(5);
        t1.setBase(7);
        System.out.println("getHeight: " + t1.getHeight());
        System.out.println("getBase: " + t1.getBase());

        //testing calculate area and perimeter
        System.out.println("Calculating Area: " + t2.calculateArea());
        System.out.println("Calculating Perimeter: " + t2.calculateCircumference());







    }
}
