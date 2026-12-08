class Vehicle {
    void start() {
        System.out.println("Vehicle starts");
    }
}

class Bike extends Vehicle {
    void start() {
        System.out.println("Bike starts using self start");
    }
}

class Overriding {
    public static void main(String[] args) {
        Vehicle obj = new Bike();
        obj.start();
    }
}		