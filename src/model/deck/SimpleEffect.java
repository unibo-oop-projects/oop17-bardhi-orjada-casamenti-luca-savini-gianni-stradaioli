package model.deck;

import java.util.List;
import java.util.function.Consumer;

import model.player.Player;

public enum SimpleEffect implements Effect {
	

	REFULL_LIFE_MEDIUM_ME(Target.ME, p -> p.rechargeLife(MEDIUM));
	
	
	private Target t;
	private Consumer<Player> f;
	
	private SimpleEffect(Target t, Consumer<Player> f) {
		this.t = t;
		this.f = f;
	}
	
	@Override
	public void active(Player player, List<Player> other) {
		switch (this.t) {
		case ALL:
			f.accept(player);
			other.forEach(p -> f.accept(p));
			break;
		case ME:
			f.accept(player);
			break;
		case OTHER:
			other.forEach(p -> f.accept(p));
			break;
		}
	}

}
