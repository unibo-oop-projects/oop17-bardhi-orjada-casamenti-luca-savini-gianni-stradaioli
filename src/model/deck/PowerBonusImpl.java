package model.deck;

import java.util.function.Consumer;

import model.player.Bonus;
import model.player.Player;

public enum PowerBonusImpl implements PowerBonus {
	
	EARN_1_ARMOR(b->b.setArmor(b.getArmor() + BASE_BONUS)),
	BUYS_CARDS_WITH_A_DISCOUNT_OF_1(b -> b.setCashSale(b.getCashSale() + BASE_BONUS)),
	WHEN_YOU_EARN_POINTS_EARN_1_MORE(b -> b.setBonusPoints(b.getBonusPoints() + BASE_BONUS)),
	WHEN_YOU_EARN_MONEY_EARN_1_MORE(b -> b.setBonusCash(b.getBonusCash() + BASE_BONUS)),
	INCREASE_THE_MAXIMUM_LIFE_OF_1(b -> b.setBonusLife(b.getBonusLife() + BASE_BONUS));
	
	//private static final int BASE_BONUS = 1;
	private Consumer<Bonus> c;
	
	private PowerBonusImpl(final Consumer<Bonus> c) {
		this.c = c;
	}
	
	@Override
	public void power(final Player player) {
		c.accept(player.getBonus());
	}
	
	@Override
        public String toString() {
                return this.name().substring(0, 1) + this.name().substring(1, this.name().length()).toLowerCase().replaceAll("_", " ");
        }

}
