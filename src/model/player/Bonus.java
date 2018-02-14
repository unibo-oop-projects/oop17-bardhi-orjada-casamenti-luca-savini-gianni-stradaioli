package model.player;

public interface Bonus {

	/**
	 * This method return the level player's armor
	 * @return the armor of the player
	 */
	int getArmor();
	
	/**
	 * This method return the level player's bonus cash
	 * @return the "bonus-cash" of the player
	 */
	int getBonusCash();
	
	/**
	 * This method return the level player's bonus points
	 * @return the "bonus-points" of the player
	 */
	int getBonusPoints();
	
	/**
	 * This method return the level player's bonus life
	 * @return the "bonus-life" of the player
	 */
	int getBonusLife();
	
	/**
	 * This method return the level player's cash sale
	 * @return the "cash-sale" of the player
	 */
	int getCashSale();
	
	/**
	 * This method return the level player's bonus damages
	 * @return the "bonus-damages" of the player
	 */
	int getBonusDamages();
	
	/**
	 * This method set the level of player's armor
	 */
	void setArmor(final int armor);
	
	/**
	 * This method set the level of player's bonus cash
	 */
	void setBonusCash(final int bonusCash);
	
	/**
	 * This method set the level of player's bonus points
	 */
	void setBonusPoints(final int bonusPoints);
	
	/**
	 * This method set the level of player's bonus life
	 */
	void setBonusLife(final int bonusLife);
	
	/**
	 * This method set the level of player's cash sale
	 */
	void setCashSale(final int CashSale);
	
	/**
	 * This method set the level of player's bonus damages
	 */
	void setBonusDamages(final int bonusDamages);
}
