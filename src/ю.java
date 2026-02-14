
abstract class VehicleFactory {
    public abstract IVehicle createVehicle();
}

class CarFactory extends VehicleFactory {
    private String brand, model, fuelType;
    public CarFactory(String brand, String model, String fuelType) {
        this.brand = brand;
        this.model = model;
        this.fuelType = fuelType;
    }
    @Override
    public IVehicle createVehicle() { return new Car(brand, model, fuelType); }
}

class MotorcycleFactory extends VehicleFactory {
    private String type;
    private double engineVolume;
    public MotorcycleFactory(String type, double engineVolume) {
        this.type = type;
        this.engineVolume = engineVolume;
    }
    @Override
    public IVehicle createVehicle() { return new Motorcycle(type, engineVolume); }
}

class TruckFactory extends VehicleFactory {
    private double capacity;
    private int axles;
    public TruckFactory(double capacity, int axles) {
        this.capacity = capacity;
        this.axles = axles;
    }
    @Override
    public IVehicle createVehicle() { return new Truck(capacity, axles); }
}

class BusFactory extends VehicleFactory {
    private int passengerCapacity;
    private String routeNumber;
    public BusFactory(int passengerCapacity, String routeNumber) {
        this.passengerCapacity = passengerCapacity;
        this.routeNumber = routeNumber;
    }
    @Override
    public IVehicle createVehicle() { return new Bus(passengerCapacity, routeNumber); }
}