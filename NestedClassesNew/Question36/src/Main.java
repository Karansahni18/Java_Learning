public class Main {

    public static void main(String[] args) {

        Vehicle.Engine car = new Car();

        car.start();

//        Car car1 = new Vehicle.Engine();
//     car1.start();


    }
}

interface Vehicle {

    interface Engine {
        void start();
    }
}

class Car implements Vehicle.Engine {
    @Override
    public void start() {
        System.out.println("Engine started");
    }
}