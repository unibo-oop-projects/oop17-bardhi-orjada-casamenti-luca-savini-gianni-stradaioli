package model.deck;

import model.player.Player;

public interface Effect {

    /**
     * @param player
     */
    public void active(Player player);

}