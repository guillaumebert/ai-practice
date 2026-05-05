import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TotalCalculatorTest {

	@Test
	@DisplayName("Given price $100 when asking total then result is $105 (Texas 5% on top of base 1)")
	void totalForOneHundredDollars_isOneHundredFive() {
		double price = 100.0;
		double expectedTotal = 105.0;

		double actual = TotalCalculator.totalForPrice(price);

		assertEquals(expectedTotal, actual, 1e-9);
	}
}
