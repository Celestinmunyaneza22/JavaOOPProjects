class Car{
    String color;
    int speed;

    void drive(){
        System.out.println("A car drive at: " +speed+ "km/h");
    }
}
public class ClassObject {
    public static void main(String[] args){
        Car mCar=new Car();
        mCar.color="red";
        mCar.speed=120;
        mCar.drive();
    }

}
