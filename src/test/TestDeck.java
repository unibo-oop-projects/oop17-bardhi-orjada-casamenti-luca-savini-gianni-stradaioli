package test;

import cards.AbstractCard;
import cards.Deck;
import cards.SimpleEffectCard;
import player.PlayerImpl;

public class TestDeck {

	public static void main(String[] args) {

		Deck deck = new Deck();

		final AbstractCard c1 = new SimpleEffectCard(1, "Pozione della vita", 2, 4, true);
		final AbstractCard c2 = new SimpleEffectCard(2, "Pozione dei soldi", 2, 3, true);
		final AbstractCard c3 = new SimpleEffectCard(3, "Pozione dei livelli", 5, 8, true);
		final AbstractCard c4 = new SimpleEffectCard(4, "Pozione della vita2", 2, 4, true);
		final AbstractCard c5 = new SimpleEffectCard(5, "Pozione dei soldi2", 3, 4, true);
		final AbstractCard c6 = new SimpleEffectCard(6, "Pozione dei livelli2", 5, 5, true);

		final PlayerImpl luca = new PlayerImpl("Luca", false);
		final PlayerImpl nicola = new PlayerImpl("Nicola", false);

		deck.getGameDeck().add(c1);
		deck.getGameDeck().add(c2);
		deck.getGameDeck().add(c3);
		deck.getGameDeck().add(c4);
		deck.getGameDeck().add(c5);
		deck.getGameDeck().add(c6);

		Deck.prepareFieldCards();

		Deck.printGameDeck();
		System.out.println(deck.fieldCards.size());
		Deck.printFieldCards();

		System.out.println("Giocatore Luca prende la carta numero 1 dal campo");
		System.out.println();
		luca.pickCard(0);

		System.out.println("Giocatore Luca prende la carta numero 2 dal campo");
		System.out.println();
		luca.pickCard(1);
		nicola.pickCard(3);

		luca.printPlayer();
		// nicola.printPlayer();

	}

}
