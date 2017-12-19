package cards;

import java.util.ArrayList;
import java.util.Collections;

public class Deck {

	private final static int NDECK = 25;
	private final static int NFIELD = 3;
	private static ArrayList<AbstractCard> gameDeck; // deck with all cards
	public static ArrayList<AbstractCard> fieldCards; // three of all deck's cards

	public Deck() {
		Deck.gameDeck = new ArrayList<>(NDECK);
		Deck.fieldCards = new ArrayList<>(3);
	}

	public void addCard(AbstractCard card) {
		gameDeck.add(card);
	}

	public static void printGameDeck() {
		System.out.println("GAMEDECK:");
		for (AbstractCard carta : Deck.gameDeck) {
			carta.printCard();
		}
		System.out.println();
	}

	public static void printFieldCards() {
		System.out.println("FIELDCARDS:");
		for (AbstractCard carta : fieldCards) {
			carta.printCard();
		}
		System.out.println();
	}

	public static void prepareFieldCards() {
		Collections.shuffle(gameDeck);
		for (int i = 0; i < NFIELD; i++) {
			fieldCards.add(i, gameDeck.get(0));
			gameDeck.remove(0);
		}
	}

	public static int getNdeck() {
		return NDECK;
	}

	public ArrayList<AbstractCard> getGameDeck() {
		return gameDeck;
	}

	public ArrayList<AbstractCard> getFieldCards() {
		return fieldCards;
	}

	public void setGameDeck(ArrayList<AbstractCard> gameDeck) {
		Deck.gameDeck = gameDeck;
	}

	public void setFieldCards(ArrayList<AbstractCard> fieldCards) {
		Deck.fieldCards = fieldCards;
	}

}
