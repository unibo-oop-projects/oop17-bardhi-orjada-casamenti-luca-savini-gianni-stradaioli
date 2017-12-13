package Cards;

import Player.Player;

public abstract class AbstractCard {
	private final int ID;
	private final int name;
	private final int price;
	protected final int value;
	private final boolean isSingleUse;

	public AbstractCard(int iD, int name, int price, int value, boolean isSingleUse) {
		ID = iD;
		this.name = name;
		this.price = price;
		this.value = value;
		this.isSingleUse = isSingleUse;
	}

	public int getID() {
		return ID;
	}

	public int getName() {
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

	@Override
	public String toString() {
		return "AbstractCard [ID=" + ID + ", name=" + name + ", price=" + price + ", value=" + value + ", isSingleUse="
				+ isSingleUse + "]";
	}

}
