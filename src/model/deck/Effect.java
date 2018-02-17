package model.deck;

import java.util.List;

import model.player.Player;

/**
 *
 */
public interface Effect {
    /**
     * 
     */
    enum Target {
        ALL, ME, OTHER
    }

    public static final int MIN = 1;
    public static final int SMALL = 2;
    public static final int MEDIUM = 3;
    public static final int HIGH = 4;
    public static final int MAX = 5;

    /**
     * @param player
     *            is player who's playing turn.
     * @param other
     *            is the list of players who are waiting his turn.
     */
    void active(Player player, List<Player> other);
}
