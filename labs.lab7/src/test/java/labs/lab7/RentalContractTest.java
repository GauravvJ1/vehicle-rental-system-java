package labs.lab7;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class RentalContractTest {

    @Test
    public void insuredContractIncludesCarPremium() {
        Rentable rentedSedan = new Car("TEST-601", "Toyota Corolla", 2020, true);
        RentalContract insuredAgreement = new RentalContract(rentedSedan, 4, true);
        assertEquals(348.0, insuredAgreement.calculateTotalPrice(), 0.001);
    }

    @Test
    public void contractWithoutInsuranceUsesRentalPriceOnly() {
        Rentable rentedSedan = new Car("TEST-602", "Toyota Corolla", 2020, true);
        RentalContract standardAgreement = new RentalContract(rentedSedan, 4, false);
        assertEquals(260.0, standardAgreement.calculateTotalPrice(), 0.001);
    }
}
