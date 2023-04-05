package edu.ncsu.csc216.wolf_tickets.model.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * This class tests the SortedList class
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class SortedListTest {

	/**
	 * This method tests the sorted listed construction
	 */
	@Test
	void testSortedList() {
		SortedList<String> a1 = new SortedList<String>();
		assertEquals(0, a1.size());
	}

	/**
	 * This method tests the add method
	 */
	@Test
	public void testAdd() {
		SortedList<String> list = new SortedList<String>();
		
		String n = null;
		assertThrows(NullPointerException.class, () -> list.add(n));
		assertEquals(0, list.size());
		assertEquals(0, list.size());
		list.add("Red");
		assertEquals(1, list.size());
		list.add("Yellow");
		assertEquals(2, list.size());
		list.add("Purple");
		assertEquals(3, list.size());
		assertEquals("Purple", list.get(0));
		assertEquals("Red", list.get(1));
		assertEquals("Yellow", list.get(2));

	}

	/**
	 * This method tests the add method
	 */
	@Test
	public void testAdd2() {
		SortedList<String> list = new SortedList<String>();
		
		String n = null;
		assertThrows(NullPointerException.class, () -> list.add(n));
		assertEquals(0, list.size());
		assertEquals(0, list.size());
		
		list.add("Yellow");
		assertEquals(1, list.size());
		list.add("Red");
		assertEquals(2, list.size());
		list.add("Purple");
		assertEquals(3, list.size());
		assertEquals("Purple", list.get(0));
		assertEquals("Red", list.get(1));
		assertEquals("Yellow", list.get(2));
	}

	/**
	 * This method tests the remove method
	 */
	@Test
	public void testRemove() {
		SortedList<String> list = new SortedList<String>();

		assertThrows(IndexOutOfBoundsException.class, () -> list.remove(0));
		assertEquals(0, list.size());

		assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
		assertEquals(0, list.size());

		assertThrows(IndexOutOfBoundsException.class, () -> list.remove(6));
		assertEquals(0, list.size());

		list.add("Red");
		list.add("Yellow");
		list.add("Purple");

		assertEquals("Purple", list.get(0));
		assertEquals("Red", list.get(1));
		assertEquals("Yellow", list.get(2));

		assertEquals("Red", list.remove(1));
		assertEquals(2, list.size());
		assertEquals("Purple", list.get(0));
		assertEquals("Yellow", list.get(1));

	}

	/**
	 * Test method for Get
	 */
	@Test
	public void testGet() {
		SortedList<String> list = new SortedList<String>();
		
		assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
		assertEquals(0, list.size());
		assertThrows(IndexOutOfBoundsException.class, () -> list.get(5));
		assertEquals(0, list.size());
		
		list.add("Red");
		list.add("Yellow");
		list.add("Purple");

		assertEquals("Purple", list.get(0));
		assertEquals("Red", list.get(1));
		assertEquals("Yellow", list.get(2));
	}

	/**
	 * Test method for size
	 */
	@Test
	public void testSize() {
		SortedList<String> list = new SortedList<String>();
		list.add("Red");
		list.add("Yellow");
		list.add("Purple");

		assertEquals("Purple", list.get(0));
		assertEquals("Red", list.get(1));
		assertEquals("Yellow", list.get(2));

		assertEquals(3, list.size());

	}

	/**
	 * This method tests the contains method
	 */
	@Test
	public void testContains() {
		SortedList<String> list = new SortedList<String>();
		list.add("Red");
		list.add("Yellow");
		list.add("Purple");

		assertTrue(list.contains("Red"));
		assertTrue(list.contains("Yellow"));
		assertTrue(list.contains("Purple"));
		assertFalse(list.contains("Green"));
	}
}
