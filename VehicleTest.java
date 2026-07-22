import static org.junit.Assert.*;
import org.junit.Test;

public class VehicleTest {

    @Test
    public void testConstructor() {

        Vehicle v = new Vehicle(
                "AB25 HGX",
                23000,
                "available",
                180);

        assertEquals("AB25 HGX",
                v.getRegistrationPlate());

        assertEquals(23000,
                v.getMileage());

        assertEquals("available",
                v.getStatus());

        assertEquals(180.0,
                v.getRentalCost(),
                0.01);
    }

    @Test
    public void testSetRegistrationPlate() {

        Vehicle v = new Vehicle(
                "A",
                1000,
                "available",
                100);

        v.setRegistrationPlate("B");

        assertEquals("B",
                v.getRegistrationPlate());
    }

    @Test
    public void testSetMileage() {

        Vehicle v = new Vehicle(
                "A",
                1000,
                "available",
                100);

        v.setMileage(5000);

        assertEquals(5000,
                v.getMileage());
    }

    @Test
    public void testSetStatus() {

        Vehicle v = new Vehicle(
                "A",
                1000,
                "available",
                100);

        v.setStatus("hired");

        assertEquals("hired",
                v.getStatus());
    }

    @Test
    public void testSetRentalCost() {

        Vehicle v = new Vehicle(
                "A",
                1000,
                "available",
                100);

        v.setRentalCost(150);

        assertEquals(150.0,
                v.getRentalCost(),
                0.01);
    }
}