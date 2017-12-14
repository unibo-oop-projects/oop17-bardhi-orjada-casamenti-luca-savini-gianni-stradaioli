package cards;

import player.Player;

public class SimpleEffectCard extends AbstractCard {

	public SimpleEffectCard(int iD, String name, int price, int value, boolean isSingleUse) {
		super(iD, name, price, value, isSingleUse);
	}

	// method for change a player's life
	@Override
	void lifeEffect(Player player) {
		player.life += this.value;
	}

	// method for change a player's money
	@Override
	void moneyEffect(Player player) {
		player.money += this.value;

	}

	// method for change a player's level
	@Override
	void levelsEffect(Player player) {
		player.level += this.value;

	}

	@Override
	public void printCard() {
		System.out.println("SimpleEffectCard[ID=" + ID + ", name=" + name + ", " + "price=" + price + ", value=" + value
				+ ", isSingleUse=" + isSingleUse + "]");
	}

}
