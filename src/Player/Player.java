package Player;

import java.util.HashSet;
import java.util.Set;

import Cards.AbstractCard;

public class Player {
	private final String name;
	public int life;
	public int money;
	public int level;
	private boolean isKing; // flag to know if the player is the King
	public Set<AbstractCard> cards; // player's cards

	// complete costructor, with all fields
	public Player(String name, int life, int money, int level, boolean isKing) {
		this.name = name;
		this.life = life;
		this.money = money;
		this.level = level;
		this.isKing = isKing;
		this.cards = new HashSet<>();
	}

	// reduced constructor with only name
	public Player(String name, boolean isKing) {
		this.name = name;
		this.life = 10;
		this.money = 0;
		this.level = 1;
		this.isKing = false;
		this.cards = new HashSet<>();
	}

	public void setCards(Set<AbstractCard> cards) {
		this.cards = cards;
	}

	public void setLife(int life) {
		this.life = life;
	}

	public void setMoney(int money) {
		this.money = money;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public void setKing(boolean isKing) {
		this.isKing = isKing;
	}

	public String getName() {
		return name;
	}

	public int getLife() {
		return life;
	}

	public int getMoney() {
		return money;
	}

	public int getLevel() {
		return level;
	}

	public boolean isKing() {
		return isKing;
	}

	public Set<AbstractCard> getCards() {
		return cards;
	}

	@Override
	public String toString() {
		return "Player [name=" + name + ", life=" + life + ", money=" + money + ", level=" + level + ", isKing="
				+ isKing + ", cards=" + cards + "]";
	}

}
