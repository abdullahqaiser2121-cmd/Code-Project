import java.util.ArrayList;

public class RentalCompany {

    public static void displayVehicles(
            ArrayList<Vehicle> rentalCompany) {

        for (Vehicle v : rentalCompany) {
            System.out.println(v);
        }
    }

    public static double calculateIncome(
            ArrayList<Vehicle> rentalCompany) {

        double total = 0;

        for (Vehicle v : rentalCompany) {
            total += v.getRentalCost();
        }

        return total;
    }

    public static void main(String[] args) {

        ArrayList<Vehicle> rentalCompany =
                new ArrayList<>();

        Car car1 =
                new Car("AB25 HGX",
                        23000,
                        "available",
                        "saloon",
                        "luxury");

        Van van1 =
                new Van("CD56 BBZ",
                        47000,
                        "hired",
                        "pickup");

        Car car2 =
                new Car("EF61 TFD",
                        1100,
                        "hired",
                        "estate",
                        "basic");

        rentalCompany.add(car1);
        rentalCompany.add(van1);
        rentalCompany.add(car2);

        System.out.println("=== Vehicle List ===");
        displayVehicles(rentalCompany);

        for (Vehicle v : rentalCompany) {
            v.setStatus("available");
        }

        System.out.println("\n=== Updated Vehicle List ===");
        displayVehicles(rentalCompany);

        System.out.println("\nTotal Daily Income = £"
                + calculateIncome(rentalCompany));
    }
}