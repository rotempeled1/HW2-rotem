package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	

	private Collectible[] collectibles;
	private int size;

	public NaiveInventory() {
		collectibles = new Collectible[INITIAL_CAPACITY];
		size = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		if(size == collectibles.length){
			Collectible[] newCollectibles = new Collectible[collectibles.length * 2];
			for(int i=0;i<size;i++){
				newCollectibles[i] = collectibles[i];
			}
			collectibles = newCollectibles;
		}
		collectibles[size] = collectible;
		size += 1;
	}

	@Override
	public float getTotalWeight() {
		float weight = 0;
		for(int i=0;i<size;i++){
			weight += collectibles[i].getWeight();
		}
		return weight;
	}

	@Override
	public int getCurrentCount() {
		return size;
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collectibles;
	}
}
