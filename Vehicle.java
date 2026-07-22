/**
 * Vehicle class for rental company
 *
 * @author Student ID:26012153
 */
public class Vehicle {

    private String registrationPlate;
    private int mileage;
    private String status;
    protected double rentalCost;

    public Vehicle(String registrationPlate,
                   int mileage,
                   String status,
                   double rentalCost) {

        this.registrationPlate = registrationPlate;
        this.mileage = mileage;
        this.status = status;
        this.rentalCost = rentalCost;
    }

    public String getRegistrationPlate() {
        return registrationPlate;
    }

    public int getMileage() {
        return mileage;
    }

    public String getStatus() {
        return status;
    }

    public double getRentalCost() {
        return rentalCost;
    }

    public void setRegistrationPlate(String registrationPlate) {
        this.registrationPlate = registrationPlate;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setRentalCost(double rentalCost) {
        this.rentalCost = rentalCost;
    }

    @Override
    public String toString() {
        return "Registration: " + registrationPlate
                + ", Mileage: " + mileage
                + ", Status: " + status
                + ", Rental Cost: £" + rentalCost;
    }
}