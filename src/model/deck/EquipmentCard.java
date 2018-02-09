package model.deck;

import model.player.Player;

public class EquipmentCard extends AbstractCard {

	public EquipmentCard(int iD, String name, int price, int value) {
		super(iD, name, price, value, false);
		// TODO Auto-generated constructor stub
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
