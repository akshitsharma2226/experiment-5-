import java.util.Scanner;

class Vehicle {
    public void display() {
        System.out.println("This is a Vehicle");
    }
}

class Car extends Vehicle {
    public void display() {
        System.out.println("This is a Car");
    }
}

class Bike extends Vehicle {
    public void display() {
        System.out.println("This is a Bike");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        Vehicle vehicle;

        if (N == 2) {
            vehicle = new Bike();
        } else if (N == 4) {
            vehicle = new Car();
        } else {
            vehicle = new Vehicle();
        }

        vehicle.display();
    }
}
