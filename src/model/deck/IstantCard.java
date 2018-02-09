package model.deck;

public class IstantCard extends AbstractCard {

	public IstantCard(int iD, String name, int price, int value) {
		super(iD, name, price, value, true);
	}

	@Override
	public void activeCard() {
		// TODO Auto-generated method stub

	}

	@Override
	public void destroyCard() {
		// TODO Auto-generated method stub

	}

	@Override
	public int getPrice() {
		// TODO Auto-generated method stub
		return 0;
	}

}
