package Cards;

import Player.Player;

public class SimpleCard extends AbstractCard {

	public SimpleCard(int iD, int name, int price, int value, boolean isSingleUse) {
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

}
