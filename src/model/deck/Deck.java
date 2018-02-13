package model.deck;

import java.util.List;
import java.util.Set;

public interface Deck {

	/**
     * create the Deck with the numbers of cards
     */
	void createDeck();
    /**
     * return the first card of deck
     */
    public Card showCards();

    /**
     * return the set of field cards
     */
    public List<Card> showFieldCards();

    /**
     * adds a card into fieldcards set
     * @param index TODO
     */
	void addCard(int index);
	
	 /**
     * remove a card into fieldcards set at selected index
     */
	public void removeCard(int index);
	

}