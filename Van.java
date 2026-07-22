public class Van extends Vehicle {

    private String vanType;
    private String loadingCapacity;

    public Van(String registrationPlate,
               int mileage,
               String status,
               String vanType) {

        super(registrationPlate,
              mileage,
              status,
              vanType.equalsIgnoreCase("boxvan") ? 150 : 120);

        this.vanType = vanType;

        if (vanType.equalsIgnoreCase("boxvan")) {
            loadingCapacity = "1.5Tonne";
        } else {
            loadingCapacity = "800Kg";
        }
    }

    public String getVanType() {
        return vanType;
    }

    public String getLoadingCapacity() {
        return loadingCapacity;
    }

    public void setVanType(String vanType) {
        this.vanType = vanType;
    }

    public void setLoadingCapacity(String loadingCapacity) {
        this.loadingCapacity = loadingCapacity;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Van Type: " + vanType
                + ", Loading Capacity: " + loadingCapacity;
    }
}