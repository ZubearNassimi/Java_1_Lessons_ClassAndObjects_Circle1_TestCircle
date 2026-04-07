package Lessons.ClassAndObjects.Circle1;

public class TestCircle
{
    public static void main(String[]args)
    {
        //instantiating object of type Circle
        Circle myCircle = new Circle(); //new and () means you are creating an object,
        System.out.println("Area = "+ myCircle.computeArea());
        System.out.println("Diameter = "+ myCircle.computeDiameter());
        System.out.println("Perimeter = "+ myCircle.computePerimeter() + "\n");

        Circle yourCircle = new Circle();
        System.out.println("Area = "+ yourCircle.computeArea());
        System.out.println("Perimeter = "+ yourCircle.computePerimeter());
        System.out.println("Diameter = "+ yourCircle.computeDiameter());

        System.out.println(myCircle);
        System.out.println(yourCircle);
    }
}
/*
you have to create an object to access the methods of a class.
because you need to create a memory space to store the content of that class
so that you can invoke it later.

when a object is created, a memory space is created
for the data member and Methods

radius = 0.0
computeArea()
computeDiameter()
computePerimeter()

this memory address is stored into myCircle

to call a method you have to type ObjectName.Method()
for example: myCircle.computeDiameter()

Creating another object will create a new memory space.
*/
