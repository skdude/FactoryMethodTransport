import java.util.Scanner;

public class ы {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VehicleFactory factory = null;

        System.out.println("Көлік түрін таңдаңыз: 1-Car, 2-Motorcycle, 3-Truck, 4-Bus");
        int choice = scanner.nextInt();
        scanner.nextLine(); // бос орынды тазалау

        switch (choice) {
            case 1:
                System.out.print("Маркасы: "); String brand = scanner.nextLine();
                System.out.print("Моделі: "); String model = scanner.nextLine();
                System.out.print("Жанармай түрі: "); String fuel = scanner.nextLine();
                factory = new CarFactory(brand, model, fuel);
                break;
            case 2:
                System.out.print("Типі (Sport/Touring): "); String type = scanner.nextLine();
                System.out.print("Қозғалтқыш көлемі: "); double vol = scanner.nextDouble();
                factory = new MotorcycleFactory(type, vol);
                break;
            case 3:
                System.out.print("Жүк көтергіштігі (тонна): "); double cap = scanner.nextDouble();
                System.out.print("Ось саны: "); int axles = scanner.nextInt();
                factory = new TruckFactory(cap, axles);
                break;
            case 4:
                System.out.print("Жолаушы сыйымдылығы: "); int pCap = scanner.nextInt();
                scanner.nextLine();
                System.out.print("Маршрут нөмірі: "); String route = scanner.nextLine();
                factory = new BusFactory(pCap, route);
                break;
            default:
                System.out.println("Қате таңдау!");
                return;
        }

        IVehicle vehicle = factory.createVehicle();
        vehicle.drive();
        vehicle.refuel();

        scanner.close();
    }
}