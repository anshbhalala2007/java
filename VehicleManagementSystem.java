import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@interface VehicleInfo {
    String value();
}

class Vehicle {
    @VehicleInfo("Registration Number")
    private String regNo;

    @VehicleInfo("Owner Name")
    private String owner;

    public Vehicle(String regNo, String owner) {
        this.regNo = regNo;
        this.owner = owner;
    }

    public void show() {
        System.out.println("Reg No: " + regNo + ", Owner: " + owner);
    }

    public void type(String vehicleType) {
        System.out.println("Vehicle Type: " + vehicleType);
    }
}

class Car {
    Vehicle vehicle;

    public Car(String regNo, String owner) {
        vehicle = new Vehicle(regNo, owner);
    }

    public void showDetails() {
        vehicle.show();
        vehicle.type("Car");
        VehicleHelper.printAnnotatedInfo(vehicle);
    }
}

class Bike {
    Vehicle vehicle;

    public Bike(String regNo, String owner) {
        vehicle = new Vehicle(regNo, owner);
    }

    public void showDetails() {
        vehicle.show();
        vehicle.type("Bike");
        VehicleHelper.printAnnotatedInfo(vehicle);
    }
}

class Truck {
    Vehicle vehicle;

    public Truck(String regNo, String owner) {
        vehicle = new Vehicle(regNo, owner);
    }

    public void showDetails() {
        vehicle.show();
        vehicle.type("Truck");
        VehicleHelper.printAnnotatedInfo(vehicle);
    }
}

class VehicleHelper {
    public static void printAnnotatedInfo(Object obj) {
        System.out.println("Annotated Field Values:");
        Field[] fields = obj.getClass().getDeclaredFields();
        for (Field field : fields) {
            if (field.isAnnotationPresent(VehicleInfo.class)) {
                field.setAccessible(true);
                try {
                    VehicleInfo info = field.getAnnotation(VehicleInfo.class);
                    Object value = field.get(obj);
                    System.out.println(info.value() + ": " + value);
                } catch (Exception e) {
                    System.out.println("Could not access field: " + field.getName());
                }
            }
        }
    }
}

public class VehicleManagementSystem{
    public static void main(String[] args) {
        Car car = new Car("GJ03AB5812", "Kavya");
        Bike bike = new Bike("GJ01KF8630", "Jayraj");
        Truck truck = new Truck("GJ03BA9568", "Milin");

        car.showDetails();
        System.out.println();
        bike.showDetails();
        System.out.println();
        truck.showDetails();
    }
}
