package player;

import java.util.HashSet;
import java.util.Set;
import cards.*;

public class Player {
	private final String name;
	public int life;
	public int money;
	public int level;
	private boolean isKing; // flag to know if the player is the King
	public Set<AbstractCard> playerCards; // player's cards

	// complete costructor, with all fields
	public Player(String name, int life, int money, int level, boolean isKing) {
		this.name = name;
		this.life = life;
		this.money = money;
		this.level = level;
		this.isKing = isKing;
		this.playerCards = new HashSet<>();
	}

	// reduced constructor with only name
	public Player(String name, boolean isKing) {
		this.name = name;
		this.life = 10;
		this.money = 0;
		this.level = 1;
		this.isKing = false;
		this.playerCards = new HashSet<>();
	}

	public void setCards(Set<AbstractCard> cards) {
		this.playerCards = cards;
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
		return playerCards;
	}

	public void pickCard(int indexCard) {
		// put choosed card on the player's hand
		this.playerCards.add(Deck.fieldCards.get(indexCard));
	}

	public void printPlayer() {
		System.out.print("Player [name=" + name + ", life=" + life + ", money=" + money + ", level=" + level
				+ ", isKing=" + isKing + ", cards= ");
		for (AbstractCard card : this.playerCards) {
			System.out.print(card.getName() + " ");
		}
		System.out.println("]");
	}
}
