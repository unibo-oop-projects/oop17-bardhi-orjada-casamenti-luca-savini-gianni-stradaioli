package model.player;

import java.util.ArrayList;
import java.util.List;

import model.deck.Card;
import model.dice.Dice;

public class PlayerImpl implements Player{
	private final String name;
	public int life;
	public int money;
	public int level;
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
		// TODO Auto-generated method stub
		return this.name;
	}

	@Override
	public int getLife() {
		// TODO Auto-generated method stub
		return this.life;
	}

	@Override
	public int getMoney() {
		// TODO Auto-generated method stub
		return this.money;
	}

	@Override
	public int getPoints() {
		// TODO Auto-generated method stub
		return this.level;
	}

	@Override
	public List<Card> getPlayerCards() {
		// TODO Auto-generated method stub
		return this.playerCards;
	}

	@Override
	public void pickCard(Card card) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void useCard(int indice) {
		// TODO Auto-generated method stub
		this.playerCards.get(indice).activeCard();
	}

	@Override
	public void loseMoney(int money) {
		// TODO Auto-generated method stub
		this.money-=money;
	}

	@Override
	public void earnMoney(int money) {
		// TODO Auto-generated method stub
		loseMoney(-money);
	}

	@Override
	public void takeDamage(int damage) {
		// TODO Auto-generated method stub
		this.life-=damage;
	}

	@Override
	public void rechargeLife(int life) {
		// TODO Auto-generated method stub
		this.life+=life;
	}

	@Override
	public void decreasePoints(int points) {
		// TODO Auto-generated method stub
		this.level-=points;
	}

	@Override
	public void increasePoints(int point) {
		// TODO Auto-generated method stub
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
