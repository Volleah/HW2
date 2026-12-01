package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	// TODO: add the fields:
	private Collectible[] collectibles;
	//       - an array of Collectibles (it may be larger than the number of items actually stored)
	private int storedItems;
	//       - an int that counts how many items are actually stored

	public NaiveInventory() {
		collectibles  = new Collectible[INITIAL_CAPACITY];
		storedItems = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		int len=collectibles.length;
		storedItems++;
		if (storedItems==len)
		{
			Collectible[] newCollectibles=new Collectible[len*2];
			for (int i=0;i<len;i++)
			{
				newCollectibles[i]=collectibles[i];
			}
			newCollectibles[storedItems-1]=collectible;
			collectibles=newCollectibles;
		}
		else
		{
			collectibles[storedItems-1]=collectible;
		}
	}

	@Override
	public float getTotalWeight() {
		float totalWeight=0;
		for (int i=0;i<=storedItems;i++)
		{
			totalWeight+=collectibles[i].getWeight();
		}
		return totalWeight;
	}

	@Override
	public int getCurrentCount() {
		return storedItems;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collectibles;
	}
}
