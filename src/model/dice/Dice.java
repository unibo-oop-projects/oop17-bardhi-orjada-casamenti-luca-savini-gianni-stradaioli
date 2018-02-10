package model.dice;

import java.util.Random;

public class Dice {

	private final static int FACES = 6;

	private int number;

	public Dice() {
		this.rollDice();
	}

	public int getNumber() {
		return number;
	}

	public void rollDice() {
		this.number = new Random().nextInt(FACES) + 1;
	}
}
