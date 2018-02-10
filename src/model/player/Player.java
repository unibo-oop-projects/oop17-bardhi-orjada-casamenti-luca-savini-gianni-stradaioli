package model.player;

import java.util.List;
import java.util.Set;

import model.deck.Card;
import model.dice.Dice;
public interface Player {

    /**
     * Returns the player's name.
     * @return
     */
    public String getName();

    /**
     * Return player's life points.
     * @return
     */
    public int getLife();

    /**
     * Return player's  money.
     * @return
     */
    public int getMoney();

    /**
     * Return player's  points.
     * @return
     */
    public int getPoints();

    /**
     * Return player's equipment cards.
     * @return
     */
    public List<Card> getPlayerCards();

    /**
     * That allows a player to active the effect of the card.
     */
	void useCard(int indice);

    /**
     * Decreases the player's money.
     * @param money
     */
    public void loseMoney(int money);

    /**
     * Increases the player's money.
     * @param money
     */
    public void earnMoney(int money);

    /**
     * Decrease the player's life points.
     * @param damage
     */
    public void takeDamages(int damage);

    /**
     * Increases the player's life points.
     * @param life
     */
    public void rechargeLife(int life);

    /**
     * Decreases the player's points.
     * @param point
     */
    public void decreasePoints(int point);

    /**
     * Inecreases the player's points.
     * @param point
     */
    public void increasePoints(int point);

    /**
     * Roll all the dices; it returns the  result.
     * @return
     */
    public List<Dice> rollDices();
    /**
     * Re-rolls the selected dices; it returns the  result.
     * @param dices 
     * @return
     */
    public List<Dice> rerollDices(List<Dice> dices);

    /**
     * Changes the  state from normal player to king, or from king to normal player.
     */
    public void changeRule();

    /**
     * This method permits a player to buy a card on the filed if the player has enough money. Otherwise it throws  the "NotEnoughMoneyException" exception.
     */
    public void pickCard(Card card);

    /**
     * This method return if player is alive or dead
     */
    public boolean isAlive();
    /**
     * 
     * @return true if the player is king, false otherwise.
     */
    boolean isKing();

}