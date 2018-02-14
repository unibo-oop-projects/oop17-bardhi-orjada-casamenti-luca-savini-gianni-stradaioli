package model.deck;

import java.util.List;

import model.player.Player;

public abstract class AbstractCard implements Card {
    protected final String name;
    protected final int price;
    protected final boolean isSingleUse;
    protected final List<Effect> effects;

    public AbstractCard(String name, int price, List<Effect> effects, boolean isSingleUse) {
        this.name = name;
        this.price = price;
        this.effects = effects;
        this.isSingleUse = isSingleUse;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getPrice() {
        return this.price;
    }

    @Override
    public boolean isSingleUse() {
        return isSingleUse;
    }

    @Override
    public String getDescription() {
        return this.effects.stream().map(Effect::toString).reduce((x,  y) -> x + " " + y).get();
    }

    public abstract void activeCard(Player player, List<Player> players);

    public abstract void destroyCard();

}
