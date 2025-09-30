import java.util.Scanner;

// Custom exception for invalid ride types
class InvalidRideTypeException extends Exception {
    public InvalidRideTypeException(String message) {
        super(message);
    }
}

// Abstract base class for rides
abstract class RideSharungSystem {
    private String driverName;
    private String vehicleNumber;
    private double distance;

    public RideSharungSystem(String driverName, String vehicleNumber, double distance) {
        this.driverName = driverName;
        this.vehicleNumber = vehicleNumber;
        this.distance = distance;
    }

    public String getDriverName() {
        return driverName;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public double getDistance() {
        return distance;
    }

    public abstract double calculateFare();
}

// Concrete class for bike rides
class BikeRide extends RideSharungSystem {
    public BikeRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }

    @Override
    public double calculateFare() {
        return getDistance() * 10;
    }
}

// Concrete class for car rides
class CarRide extends RideSharungSystem {
    public CarRide(String driverName, String vehicleNumber, double distance) {
        super(driverName, vehicleNumber, distance);
    }

    @Override
    public double calculateFare() {
        return getDistance() * 20;
    }
}

public class RideSharingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Welcome to Ride-Sharing System");
        System.out.println("=============================");
        
        // Get ride type from user
        System.out.print("\nEnter ride type (bike/car): ");
        String rideType = scanner.nextLine().toLowerCase();
        
        // Get distance from user
        System.out.print("Enter distance in kilometers: ");
        double distance = scanner.nextDouble();
        
        try {
            // Validate ride type
            if (!rideType.equals("bike") && !rideType.equals("car")) {
                throw new InvalidRideTypeException("Invalid ride type. Please enter 'bike' or 'car'.");
            }
            
            // Validate distance
            if (distance <= 0) {
                throw new IllegalArgumentException("Distance must be greater than 0.");
            }

            // Create appropriate ride object based on type
            RideSharungSystem ride;
            if (rideType.equals("bike")) {
                ride = new BikeRide("John Doe", "KA-01-BI-1234", distance);
            } else {
                ride = new CarRide("Jane Smith", "KA-01-CAR-5678", distance);
            }

            // Display ride details
            System.out.println("\nRide Details:");
            System.out.println("==============");
            System.out.println("Driver: " + ride.getDriverName());
            System.out.println("Vehicle No: " + ride.getVehicleNumber());
            System.out.printf("Distance: %.2f km%n", ride.getDistance());
            System.out.printf("Fare: ₹%.2f%n", ride.calculateFare());

        } catch (InvalidRideTypeException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}