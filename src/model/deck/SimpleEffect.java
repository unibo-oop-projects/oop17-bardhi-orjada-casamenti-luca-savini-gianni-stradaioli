package model.deck;

import java.util.List;
import java.util.function.Consumer;

import model.player.Player;

public enum SimpleEffect implements Effect {
	

	REFULL_LIFE_MEDIUM_ME(Target.ME, p -> p.rechargeLife(MEDIUM)),
	REFULL_LIFE_HIGH_ME(Target.ME, p -> p.rechargeLife(HIGH)),
	REFULL_LIFE_SMALL_ME(Target.ME, p -> p.rechargeLife(SMALL)),
	
	TAKE_DEMAGE_SMALL_OTHER(Target.OTHER, p -> p.takeDamage(SMALL)),
	TAKE_DEMAGE_MEDIUM_OTHER(Target.OTHER, p -> p.takeDamage(MEDIUM)),
	TAKE_DAMAGES_HIGH_OTHER(Target.OTHER, p -> p.takeDamage(HIGH)),
	TAKE_DAMAGES_MEDIUM_ALL(Target.ALL, p -> p.takeDamage(MEDIUM)),
	
	
	INCREASE_POINTS_SMALL_ME(Target.ME, p -> p.increasePoints(SMALL)),
	INCREASE_POINTS_MEDIUM_ME(Target.ME, p-> p.increasePoints(MEDIUM)),
	INCREASE_POINT_HIGH_ME(Target.ME, p -> p.increasePoints(HIGH)),
	DECREASE_POINTS_MAX_ALL(Target.ALL, p -> p.decreasePoints(MAX)),
	DECREASE_POINTS_SMALL_OTHER(Target.OTHER, p -> p.decreasePoints(SMALL)),
	
	INCREASE_MONEY_MEDIUM_ME(Target.ME, p -> p.earnMoney(MEDIUM)),
	INCREASE_MONEY_SMALL_ME(Target.ME, p ->  p.earnMoney(SMALL)),
	DECREASE_MONEY_SMALL_OTHER(Target.OTHER, p ->  p.loseMoney(SMALL)),
	DECREASE_MONEY_SMALL_ALL(Target.ALL, p ->  p.loseMoney(SMALL));
	
	
	
	
	
	
	
	
	
	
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
