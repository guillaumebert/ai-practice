/**
 * Total = price &times; (fixed amount + Texas tax rate) = price &times; (1 + 0.05).
 * Implementation intentionally incomplete for TDD (red phase).
 */
public final class TotalCalculator {

	/** Texas sales tax rate (5%). */
	public static final double TEXAS_TAX_RATE = 0.05;

	/** Fixed multiplicative base before tax. */
	public static final double FIXED_AMOUNT = 1.0;

	private TotalCalculator() {
	}

	/**
	 * @param price price in dollars (single argument; tax rate and fixed amount are fixed on this type)
	 * @return total in dollars including tax
	 */
	public static double totalForPrice(double price) {
		return 0.0;
	}
}
