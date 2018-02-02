package model;

import java.util.Random;

public class Dice {
	
	private final static int DEFAULT_EDGES = 6;
	
	private int result;
	private int edges;
	
	public Dice(int edges) {
		this.edges = edges;
		this.result = new Random().nextInt(edges) + 1;
	}
	
	public Dice() {
		this(DEFAULT_EDGES);
	}

	public int getNumber() {
		return result;
	}

	public void roll() {
		this.result = new Random().nextInt(this.edges) + 1;
	}
	
}
