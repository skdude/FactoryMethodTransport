interface IVehicle {
    void drive();
    void refuel();
}


class Car implements IVehicle {
    private String brand, model, fuelType;

    public Car(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }

    @Override
    public void drive() {
        System.out.println("Автомобиль " + brand + " " + model + " жолда келе жатыр.");
    }

    @Override
    public void refuel() {
        System.out.println("Автомобильге " + fuelType + " жанармайы құйылды.");
    }
}

class Motorcycle implements IVehicle {
    private String type; // спорттық немесе туристік
    private double engineVolume;

    public Motorcycle(String type, double engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }

    @Override
    public void drive() {
        System.out.println(type + " мотоциклі (көлемі: " + engineVolume + ") зулап барады.");
    }

    @Override
    public void refuel() {
        System.out.println("Мотоциклге бензин құйылды.");
    }
}

class Truck implements IVehicle {
    private double capacity;
    private int axles;

    public Truck(double capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }

    @Override
    public void drive() {
        System.out.println("Жүк көлігі (жүк көтергіштігі: " + capacity + "т, ось саны: " + axles + ") жүк тасымалдауда.");
    }

    @Override
    public void refuel() {
        System.out.println("Жүк көлігіне дизель құйылды.");
    }
}

class Bus implements IVehicle {
    private int passengerCapacity;
    private String routeNumber;

    public Bus(int passengerCapacity, String routeNumber) {
        this.passengerCapacity = passengerCapacity;
        this.routeNumber = routeNumber;
    }

    @Override
    public void drive() {
        System.out.println("Автобус (№" + routeNumber + " маршрут, " + passengerCapacity + " адам) аялдамаға жақындады.");
    }

    @Override
    public void refuel() {
        System.out.println("Автобусқа газ толтырылды.");
    }
}