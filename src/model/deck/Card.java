package model.deck;

import java.util.List;

import model.player.Player;

public interface Card {

	/**
	 * active the effect of the Card
	 * @param player TODO
	 * @param players TODO
	 */
	public void activeCard(Player player, List<Player> players);

	/**
	 * Destroy this "single-use" card
	 */
	public void destroyCard();

	/**
	 * return the price of Card
	 */
	public int getPrice();
	
	/**
	 * return if card is istant or equipment
	 */
	public boolean isSingleUse();
	
	/**
	 * return the name of card
	 */
	public String getName();

}
