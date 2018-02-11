package model.deck;

import java.util.Set;

public interface Deck {

	/**
     * create the Deck with the numbers of cards
     */
	void createDeck(int ncards);
    /**
     * return the first card of deck
     */
    public Card showCards();

    /**
     * return the set of field cards
     */
    public Set<Card> showFieldCards();

    /**
     * adds a card into fieldcards set
     */
	void addCard();
	

}