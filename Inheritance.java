class Vehicle
{
    public void start()
    {
        System.out.println("vehicle started..");
    }
}
class Car extends Vehicle{
    public void drive()
    {
        System.out.println("Driving a car");
    }
}
public class Inheritance {
 public static void main(String[] args) {
    Car obj=new Car();
    obj.start();
    obj.drive();
 }   
}
