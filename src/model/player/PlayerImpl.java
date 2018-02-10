package model.player;

import java.util.ArrayList;
import java.util.List;

import model.deck.Card;
import model.dice.Dice;

public class PlayerImpl implements Player {
	private final String name;
	private int life;
	private int money;
	private int level;
	private boolean isKing; // flag to know if the player is the King
	private List<Card> playerCards; // player's cards
	private static List<Dice> dices = new ArrayList<>(6);
	private static int MAX_LIFE;

	// complete costructor, with all fields
	public PlayerImpl(String name, int life, int money) {
		this.name = name;
		this.life = life;
		this.money = money;
		this.level = 0;
		this.playerCards = new ArrayList<>();
		for (int i = 0; i < 6; i++) {
			dices.add(new Dice());
		}
		MAX_LIFE = life;
	}

	@Override
	public String getName() {

		return this.name;
	}

	@Override
	public int getLife() {

		return this.life;
	}

	@Override
	public int getMoney() {

		return this.money;
	}

	@Override
	public int getPoints() {

		return this.level;
	}

	@Override
	public List<Card> getPlayerCards() {

		return this.playerCards;
	}

	@Override
	public void pickCard(Card card) {
		if(this.money >= card.getPrice()) {
			this.loseMoney(card.getPrice());
			this.playerCards.add(card);
		}
	}

	@Override
	public void useCard(int indice) {
		this.playerCards.get(indice).activeCard(null, null);
	}

	@Override
	public void loseMoney(int money) {
		this.money = this.money- money < 0 ? 0 : this.money - money;
	}

	@Override
	public void earnMoney(int money) {
		loseMoney(-money);
	}

	@Override
	public void takeDamages(int damage) {
		this.life = this.life - damage < 0 ? 0: this.life - damage;
	}

	@Override
	public void rechargeLife(int life) {

		//controllo se supero il valore massimo di vita, in quel caso la vita = MAX
		this.life = this.life + life > MAX_LIFE ? MAX_LIFE : this.life + life;
	}

	@Override
	public void decreasePoints(int points) {

		this.level = this.level - points < 0 ? 0 : this.level - points;
	}

	@Override
	public void increasePoints(int point) {

		decreasePoints(-point);
	}

	@Override
	public List<Dice> rollDices() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Dice> rerollDices(List<Dice> dices) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void changeRule() {
		this.isKing = !isKing;
	}

	@Override
	public boolean isAlive() {
		return this.life != 0;
	}

	@Override
	public boolean isKing() {
		return this.isKing;
	}

}
