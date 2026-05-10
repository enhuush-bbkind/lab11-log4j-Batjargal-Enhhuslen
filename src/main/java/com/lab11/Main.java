public class Main {
    public static void main(String[] args) {

        Car myCar = new Car("Улаан", "Toyota");

        System.out.println("Миний машин: " + myCar.getColor() + " " + myCar.getModel());

        myCar.accelerate(20);
        myCar.accelerate(30);
        myCar.stop();
    }
}
