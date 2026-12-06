package il.ac.tau.cs.software1.inventory;

/*
 * A simple array-based Inventory (Question 6).
 */
public class NaiveInventory implements Inventory {

	private static final int INITIAL_CAPACITY = 100;

	// ===== שאלה 6: שני השדות (חדש) =====
	// המערך יכול להיות ארוך ממספר הפריטים, והמונה אומר כמה תאים בו באמת מלאים
	private Collectible[] collArr;
	private int count;
	// ===== סוף השדות =====

	public NaiveInventory() {
		// ===== שאלה 6 (חדש): מלאי חדש ריק, עם מערך באורך ההתחלתי =====
		collArr = new Collectible[INITIAL_CAPACITY];
		count = 0;
	}

	@Override
	public void collect(Collectible collectible) {
		// ===== שאלה 6 (חדש) =====
		// אם המערך מלא: יוצרים מערך כפול באורכו, ומעתיקים אליו את הפריטים באותו סדר
		if (count == collArr.length) {
			Collectible[] bigger = new Collectible[collArr.length * 2];
			for (int i = 0; i < count; i++) {
				bigger[i] = collArr[i];
			}
			collArr = bigger;
		}
		// מכניסים את הפריט לתא הפנוי הבא ומגדילים את המונה
		collArr[count] = collectible;
		count++;
	}

	@Override
	public float getTotalWeight() {
		// ===== שאלה 6 (חדש): סכום המשקלים של הפריטים השמורים בלבד =====
		float total = 0.f;
		for (int i = 0; i < count; i++) {
			total += collArr[i].getWeight();
		}
		return total;
	}

	@Override
	public int getCurrentCount() {
		return count; // ===== שאלה 6 (חדש) =====
	}

	// Returns the array of Collectibles that is stored in the field of this class
	public Collectible[] getCollArr() {
		return collArr; // ===== שאלה 6 (חדש) =====
	}
}
