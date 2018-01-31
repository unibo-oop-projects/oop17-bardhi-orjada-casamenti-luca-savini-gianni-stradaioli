package cards;

import player.Player;

public interface Effect {

    /**
     * @param player
     */
    public void active(Player player);

}