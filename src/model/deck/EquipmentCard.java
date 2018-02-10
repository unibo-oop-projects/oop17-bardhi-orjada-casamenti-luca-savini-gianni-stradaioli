package model.deck;

import java.util.List;

import model.player.Player;

public class EquipmentCard extends AbstractCard {

	public EquipmentCard(String name, List<Effect> effects, int price) {
		super(name, price, effects, false);
	}

	@Override
	public void activeCard(Player player, List<Player> players) {
		// TODO Auto-generated method stub

	}

	@Override
	public void destroyCard() {
		// TODO Auto-generated method stub

	}

	@Override
	public int getPrice() {
		// TODO Auto-generated method stub
		return 0;
	}

}
