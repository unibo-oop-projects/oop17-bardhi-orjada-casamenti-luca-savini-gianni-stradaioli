package model;

import java.util.ArrayList;
import java.util.List;

public class PlayerImpl implements Player{
	private final String name;
	private int life;
	private int money;
	private int level;
	private boolean isKing; // flag to know if the player is the King
	private List<Card> playerCards; // player's cards
	private static List<Dice> dices = new ArrayList<>(6);
	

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
		// TODO Auto-generated method stub
		
	}

	@Override
	public void useCard(int indice) {
		this.playerCards.get(indice).activeCard();
	}

	@Override
	public void loseMoney(int money) {
		this.money-=money;
	}

	@Override
	public void earnMoney(int money) {
		loseMoney(-money);
	}

	@Override
	public void takeDamage(int damage) {
		this.life-=damage;
	}

	@Override
	public void rechargeLife(int life) {
		this.life+=life;
	}

	@Override
	public void decreasePoints(int points) {
		this.level-=points;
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
		// TODO Auto-generated method stub
		if(isKing) {
			isKing = false;
		}else {
			isKing = true;
		}
	}
}
