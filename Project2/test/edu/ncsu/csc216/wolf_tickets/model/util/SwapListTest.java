package edu.ncsu.csc216.wolf_tickets.model.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * This class tests the SwapList class
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 */
public class SwapListTest {

	/**
	 * This method tests the SwapLIst construction
	 */
	@Test
	public void testSwapList() {
		SwapList<String> list = new SwapList<String>();
		assertEquals(0, list.size());

		assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));

	}

	/**
	 * This method tests the add method
	 */
	@Test
	public void testAdd() {
		SwapList<String> list = new SwapList<String>();
		String str1 = "Apple";
		list.add(str1);
		assertEquals(1, list.size());
		assertEquals("Apple", list.get(0));

		String str2 = "Bannana";
		list.add(str2);
		assertEquals(2, list.size());
		assertEquals("Bannana", list.get(1));

		assertThrows(IndexOutOfBoundsException.class, () -> list.get(2));

		assertThrows(NullPointerException.class, () -> list.add(null));
	}

	/**
	 * This method tests the remove method
	 */
	@Test
	public void testRemove() {
		SwapList<String> list = new SwapList<String>();
		String str1 = "Name";
		String str2 = "Number";
		String str3 = "Height";
		String str4 = "Weight";

		list.add(str1); // idx 0
		list.add(str2); // idx 1
		list.add(str3); // idx 2
		list.add(str4); // idx3

		assertEquals(str3, list.remove(2));

		assertEquals(str4, list.get(2));

		list.remove(1);
		assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));

	}

	/**
	 * This method tests the moveUp method
	 */
	@Test
	public void testMoveUp() {
		SwapList<String> list = new SwapList<String>();
		String str1 = "Red";
		String str2 = "Orange";
		String str3 = "Yellow";
		String str4 = "Blue";

		list.add(str1); // idx 0
		list.add(str2); // idx 1
		list.add(str3); // idx 2
		list.add(str4); // idx3

		list.moveUp(3);
		assertEquals(str3, list.get(3));
		assertEquals(str4, list.get(2));

		list.moveUp(0);
		assertEquals(str1, list.get(0));

	}

	/**
	 * This method tests the moveDown method
	 */
	@Test
	public void testMoveDown() {
		SwapList<String> list = new SwapList<String>();
		String str1 = "Annoying";
		String str2 = "Smart";
		String str3 = "Kind";
		String str4 = "Pretty";

		list.add(str1); // idx 0
		list.add(str2); // idx 1
		list.add(str3); // idx 2
		list.add(str4); // idx3

		list.moveDown(2);
		assertEquals(str3, list.get(3));
		assertEquals(str4, list.get(2));

		list.moveDown(3);
		assertEquals(str3, list.get(3));
	}

	/**
	 * This method tests the moveToFront method
	 */
	@Test
	public void testMoveToFront() {
		SwapList<String> list = new SwapList<String>();
		String str1 = "Start";
		String str2 = "End";
		String str3 = "Middle";
		String str4 = "During";

		list.add(str1); // idx 0
		list.add(str2); // idx 1
		list.add(str3); // idx 2
		list.add(str4); // idx3

		list.moveToFront(2);
		assertEquals(str3, list.get(0));
		assertEquals(str1, list.get(1));
		assertEquals(str2, list.get(2));
		assertEquals(str4, list.get(3));

		// str2
		// str3
		// str1
		// str4

		list.moveToFront(2);
		assertEquals(str3, list.get(1));
		assertEquals(str2, list.get(0));
		assertEquals(str1, list.get(2));

	}

	/**
	 * This method tests the move to back method
	 */
	@Test
	public void testMoveToBack() {
		SwapList<String> list = new SwapList<String>();
		String str1 = "NCSU";
		String str2 = "UNC";
		String str3 = "LSU";
		String str4 = "ECU";
		String str5 = "APP";

		list.add(str1); // idx 0
		list.add(str2); // idx 1
		list.add(str3); // idx 2
		list.add(str4); // idx3
		list.add(str5); // idx4

		list.moveToBack(0);
		assertEquals(str1, list.get(4));
		assertEquals(str2, list.get(0));
		assertEquals(str3, list.get(1));
		assertEquals(str4, list.get(2));
		assertEquals(str5, list.get(3));

		list.moveToBack(1);

		assertEquals(str2, list.get(0));
		assertEquals(str4, list.get(1));
		assertEquals(str1, list.get(3));

	}

}
