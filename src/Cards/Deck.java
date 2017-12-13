package Cards;

import java.util.ArrayList;
import Player.Player;

public class Deck {
	private final static int NDECK = 25;
	public ArrayList<AbstractCard> gameDeck; // deck with all cards
	public ArrayList<AbstractCard> fieldCards; // three of all deck's cards

	public Deck(ArrayList<AbstractCard> gameDeck) {
		this.gameDeck = new ArrayList<>(NDECK);
		this.fieldCards = new ArrayList<>(3);
	}

	public void pickCard(Player player, int indexCard) {
		// put choosed card on the player's hand
		player.cards.add(this.fieldCards.get(indexCard));
		// replace field card with another deck card
		this.fieldCards.set(indexCard, this.gameDeck.get(0));
	}
}
