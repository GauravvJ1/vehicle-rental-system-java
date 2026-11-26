package labs.lab7;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CarTest {

    @Test
    public void automaticCarUsesHigherDailyRate() {
        Car automaticSedan = new Car("TEST-401", "Toyota Corolla", 2020, true);
        assertEquals(195.0, automaticSedan.calculateRentalPrice(3), 0.001);
    }

    @Test
    public void manualCarUsesLowerDailyRate() {
        Car manualSedan = new Car("TEST-402", "Honda Civic", 2021, false);
        assertEquals(165.0, manualSedan.calculateRentalPrice(3), 0.001);
    }

    @Test
    public void gpsOptionAddsTenPerDay() {
        Car navigationSedan = new Car("TEST-403", "Honda Civic", 2021, false);
        assertEquals(195.0, navigationSedan.calculateRentalPrice(3, true), 0.001);
        assertEquals(165.0, navigationSedan.calculateRentalPrice(3, false), 0.001);
    }

    @Test
    public void carInsuranceAddsTenPercent() {
        Car insuredSedan = new Car("TEST-404", "BMW 7 Series", 2023, true);
        assertEquals(88.0, insuredSedan.calculateInsurancePremium(4), 0.001);
    }

    @Test
    public void carDescriptionShowsTransmission() {
        Car checkedSedan = new Car("TEST-405", "Toyota Corolla", 2020, true);
        assertTrue(checkedSedan.toString().contains("[Automatic]"));
    }
}
