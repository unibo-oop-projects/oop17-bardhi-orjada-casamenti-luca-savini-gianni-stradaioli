package model.deck;

public interface Card {

	/**
	 * active the effect of the Card
	 */
	public void activeCard();

	/**
	 * Destroy thi "single-use" card
	 */
	public void destroyCard();

	/**
	 * return the price of Card
	 */
	public int getPrice();

}
