package player;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import cards.*;

public class PlayerImpl implements Player{
	private final String name;
	public int life;
	public int money;
	public int level;
	private boolean isKing; // flag to know if the player is the King
	public Set<Card> playerCards; // player's cards

	// complete costructor, with all fields
	public PlayerImpl(String name, int life, int money, int level, boolean isKing) {
		this.name = name;
		this.life = life;
		this.money = money;
		this.level = level;
		this.isKing = isKing;
		this.playerCards = new HashSet<>();
	}

	// reduced constructor with only name
	public PlayerImpl(String name, boolean isKing) {
		this.name = name;
		this.life = 10;
		this.money = 0;
		this.level = 1;
		this.isKing = false;
		this.playerCards = new HashSet<>();
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int getLife() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getMoney() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getPoints() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Set<Card> getPlayerCards() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void pickCard() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void useCard() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void loseMoney(int money) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void earnMoney(int money) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void takeDamage(int damage) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void rechargeLife(int life) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void decreasePoints(int point) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void increasePoints(int point) {
		// TODO Auto-generated method stub
		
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
		
	}
}
