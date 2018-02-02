package model.dice;

public class Dice {
	private int number;
	
	public Dice() {
		this.number = (int)((Math.random()*6)+1);
	}

	public int getNumber() {
		return number;
	}

	public void rollDice(int number) {
		this.number = (int)((Math.random()*6)+1);
	}
	
}
