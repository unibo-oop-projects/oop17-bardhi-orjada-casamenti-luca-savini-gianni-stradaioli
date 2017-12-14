package cards;

import java.util.ArrayList;
import java.util.Collections;
import player.*;

public class Deck {
	private final static int NDECK = 25;
	public ArrayList<AbstractCard> gameDeck; // deck with all cards
	public ArrayList<AbstractCard> fieldCards; // three of all deck's cards

	public Deck() {
		this.gameDeck = new ArrayList<>(NDECK);
		this.fieldCards = new ArrayList<>(3);
	}

	public void addCard(AbstractCard c1) {
		gameDeck.add(c1);
	}
	public void printGameDeck() {
		System.out.println("GAMEDECK:");
		for(AbstractCard carta : gameDeck) {
			carta.printCard();
		}
		System.out.println();
	}
	public void printFieldCards() {
		System.out.println("FIELDCARDS:");
		for(AbstractCard carta : fieldCards) {
			carta.printCard();
		}
		System.out.println();
	}
	public void prepareFieldCards(){
		Collections.shuffle(gameDeck);
		for(int i = 0; i<3;i++) {
			fieldCards.add(i, this.gameDeck.get(0));
			this.gameDeck.remove(0);
		}
	}
	
}
