package model.deck;

import java.util.List;

import model.player.Player;

public class EquipmentCard extends AbstractCard {

	private final List<PowerBonus> pb;;
	
	public EquipmentCard(final String name, final List<Effect> effects, final int price, final List<PowerBonus> pb) {
		super(name, price, effects, false);
		this.pb = pb;
	}

	@Override
	public void activeCard(final Player player, final List<Player> players) {
		effects.forEach(e -> e.active(player, players));
		pb.forEach(p -> p.power(player));
	}

	@Override
	public void destroyCard() {
		// TODO Auto-generated method stub

	}

}
