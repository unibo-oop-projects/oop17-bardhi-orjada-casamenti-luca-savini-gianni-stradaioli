package model.deck;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DeckImpl implements Deck {

	public Set<Card> fieldCards = new HashSet<>(3); 
	private List<Card> deckCards = new ArrayList<>(); 
	private int ncards;
	
	public DeckImpl(int ncards) {
		this.ncards = ncards;
	}
	
	@Override
	public void createDeck(int ncards) {
		
		for (int i = 0; i < ncards; i++) {
//			da implementare con la creazione
//			di un deck di tot carte
			
		}
		for (int i = 0; i < 3; i++) {
			//put the first three cards of deck into fieldcards set
			fieldCards.add(deckCards.get(0));
			deckCards.remove(0);
		}
	}

	@Override
	public void addCard() {
		// TODO Auto-generated method stub
			fieldCards.add(deckCards.get(0));
			deckCards.remove(0);
	}

	@Override
	public Card showCards() {
		// TODO Auto-generated method stub
		return deckCards.get(0);
	}

	@Override
	public Set<Card> showFieldCards() {
		// TODO Auto-generated method stub
		return this.fieldCards;
	}


	

}
