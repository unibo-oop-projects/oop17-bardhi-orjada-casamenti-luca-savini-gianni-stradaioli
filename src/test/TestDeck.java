package test;

import cards.AbstractCard;
import cards.Deck;
import cards.SimpleEffectCard;
import player.Player;

public class TestDeck {

	public static void main(String[] args) {
		Deck mazzo = new Deck();

		final AbstractCard c1 = new SimpleEffectCard(1, "Pozione della vita", 2, 4, true);
		final AbstractCard c2 = new SimpleEffectCard(2, "Pozione dei soldi", 2, 3, true);
		final AbstractCard c3 = new SimpleEffectCard(3, "Pozione dei livelli", 5, 8, true);
		final AbstractCard c4 = new SimpleEffectCard(4, "Pozione della vita2", 2, 4, true);
		final AbstractCard c5 = new SimpleEffectCard(5, "Pozione dei soldi2", 3, 4, true);
		final AbstractCard c6 = new SimpleEffectCard(6, "Pozione dei livelli2", 5, 5, true);
		
		final Player luca = new Player("Luca", false);
		final Player nicola = new Player("Nicola", false);

		mazzo.gameDeck.add(c1);
		mazzo.gameDeck.add(c2);
		mazzo.gameDeck.add(c3);
		mazzo.gameDeck.add(c4);
		mazzo.gameDeck.add(c5);
		mazzo.gameDeck.add(c6);
		
		mazzo.prepareFieldCards();
		
		mazzo.printGameDeck();
		mazzo.printFieldCards();
		
		luca.printPlayer();
		nicola.printPlayer();
		
		luca.pickCard(0);
		//luca.printPlayer();
		//nicola.printPlayer();
		
	}

}
