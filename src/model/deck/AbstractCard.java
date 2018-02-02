package model.deck;

public abstract class AbstractCard implements Card{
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
		return this.price;
	}

	public int getValue() {
		return value;
	}

	public boolean isSingleUse() {
		return isSingleUse;
	}

	public abstract void activeCard();

    public abstract void destroyCard();

}
