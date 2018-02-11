package model.deck;

import java.util.List;

import model.player.Player;

public class IstantCard extends AbstractCard {

	public IstantCard(String name, int price, List<Effect> effects) {
		super(name, price, effects, true);
	}

	@Override
	public void activeCard(Player player, List<Player> other) {
		effects.forEach(e -> {e.active(player,other);});
	}

	@Override
	public void destroyCard() {
		// TODO Auto-generated method stub
	}

	@Override
	public int getPrice() {
		return this.price;
	}


}
