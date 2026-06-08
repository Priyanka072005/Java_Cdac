public interface Shape{
    double PI = 3.14;//static,final,public
    double calcArea();//public, abstract
    double calPeri();
}

public class Rectangle implements Shape{
    private double length;
    private double breadth;

    public Rectangle(double length, double breadth){
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    public double calArea(){
        return this.length*this.breadth;
    }

    @Override
    public double calPeri(){
        return 2*(this.length + this.breadth);
    }

}

public class Circle implements Shape{
    private double radius;

    public Circle(double radius){
        this.radius = radius;
    }

    public double calArea(){
        return Shape.PI*this.radius*this.radius;
    }

    public double calPeri(){
        return 2 * Shape.PI * this.radius;
    }
}

public class Square implements Shape{
    private double side;

    public Square(double side){
        this.side = side;
    }

    public double calArea(){
        return this.side * this.side;
    }

    public double calPeri(){
        return 4 * this.side;
    }

}

public class Program{
    public static void main(String[] args){
        Shape rect = new Rectangle(12,4);
        System.out.println("Area of rectangle:"+rect.calcArea());
        Syste.out.println("Perimeter of rectangle:"+rect.calPeri());

        Shape c = new Circle(4);
        System.out.println("Area of circle:"+c.calArea());
        System.out.println("Perimeter of circle:"+c.calPeri());

        Shape sq = new Square(8);
        System.out.println("area of square:"+sq.calArea());
        System.out.println("Perimeter of square:"+sq.calPeri());
    }
}