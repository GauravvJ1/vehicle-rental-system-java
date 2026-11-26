package labs.lab7;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class TruckTest {

    @Test
    public void truckRateIncludesLoadCapacity() {
        Truck freightTruck = new Truck("TEST-501", "Volvo FH", 2019, 12.0);
        assertEquals(420.0, freightTruck.calculateRentalPrice(2), 0.001);
    }

    @Test
    public void truckInsuranceAddsFiftyPercent() {
        Truck coveredTruck = new Truck("TEST-502", "Volvo FH", 2019, 12.0);
        assertEquals(60.0, coveredTruck.calculateInsurancePremium(2), 0.001);
    }
}
