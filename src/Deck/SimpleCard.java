package Deck;

import Player.Player;

public class SimpleCard extends AbstractCard {

	public SimpleCard(int iD, int name, int price, int value, boolean isSingleUse) {
		super(iD, name, price, value, isSingleUse);
	}

	// method for change a player's life
	@Override
	void lifeEffect(Player player, int value) {
		player.life += value;
	}

	// method for change a player's money
	@Override
	void moneyEffect(Player player, int value) {
		player.money += value;

	}

	// method for change a player's level
	@Override
	void levelsEffect(Player player, int value) {
		player.level += value;

	}

}
