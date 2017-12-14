package cards;

import player.Player;

public abstract class AbstractCard {
	protected final int ID;
	protected final String name;
	protected final int price;
	protected final int value;
	protected final boolean isSingleUse;

	public AbstractCard(int iD, String name, int price, int value, boolean isSingleUse) {
		ID = iD;
		this.name = name;
		this.price = price;
		this.value = value;
		this.isSingleUse = isSingleUse;
	}

	public int getID() {
		return ID;
	}

	public String getName() {
		return name;
	}

	public int getPrice() {
		return price;
	}

	public int getValue() {
		return value;
	}

	public boolean isSingleUse() {
		return isSingleUse;
	}

	abstract void lifeEffect(Player player);

	abstract void moneyEffect(Player player);

	abstract void levelsEffect(Player player);

	public abstract void printCard();

}
