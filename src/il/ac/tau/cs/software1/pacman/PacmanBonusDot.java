package il.ac.tau.cs.software1.pacman;

import il.ac.tau.cs.software1.components.*;

public class PacmanBonusDot extends PacmanBonus {

	private static final float DOT_WEIGHT = 1;
	private static final float DOT_PRICE = 12;

	public PacmanBonusDot(PacmanGridComponent initialPosition) {
		super(initialPosition);
		this.imageComponent = new ImageComponent("bonus-dot");
		this.bonusScore = 10;
	}

	// The two methods below belong to the Collectible interface (Question 8)

	@Override
	public float getWeight() {
		return DOT_WEIGHT;
	}

	@Override
	public float getPrice() {
		return DOT_PRICE;	
	}
}
