public class Car extends Vehicle {

    private String carType;
    private String style;

    public Car(String registrationPlate,
               int mileage,
               String status,
               String carType,
               String style) {

        super(registrationPlate,
              mileage,
              status,
              style.equalsIgnoreCase("luxury") ? 180 : 100);

        this.carType = carType;
        this.style = style;
    }

    public String getCarType() {
        return carType;
    }

    public String getStyle() {
        return style;
    }

    public void setCarType(String carType) {
        this.carType = carType;
    }

    public void setStyle(String style) {
        this.style = style;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Car Type: " + carType
                + ", Style: " + style;
    }
}