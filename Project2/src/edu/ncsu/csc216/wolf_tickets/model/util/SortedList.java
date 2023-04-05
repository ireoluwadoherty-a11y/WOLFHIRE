/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.util;

/**
 * This is a node based list that keeps its objects in sorted order based on the
 * comparable interface.
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 * @param <E> a generic type parameter
 */
public class SortedList<E extends Comparable<E>> implements ISortedList<E> {
	/** The size of the list, number of elements in the linkedList */
	private int size;

	/**
	 * Stores the first ListNode that holds the first element in the list and
	 * reference to the next ListNode
	 */
	private ListNode front;

	/**
	 * SortedList constructor
	 */
	public SortedList() {
		front = null;
		size = 0;
	}

	/**
	 * Adds the element to the list in sorted order.
	 * 
	 * @param element element to add
	 * @throws NullPointerException     if element is null
	 * @throws IllegalArgumentException if element cannot be added
	 */
	@Override
	public void add(E element) {
		if (element == null) {
			throw new NullPointerException("Cannot add null element.");
		}

		ListNode current = front;
		for (int i = 0; i < size; i++) {
			int comparingResult = element.compareTo(current.data);
			if (comparingResult == 0) {
				throw new IllegalArgumentException("Cannot add duplicate element.");
			}
			current = current.next;
		}

		ListNode newElement = new ListNode(element);

		if (front == null) {
			front = newElement;
		} else {
			newElement.next = front;
			front = newElement;
		}
		size++;
		current = front;
		while (current.next != null) {
			int comparingResult = current.data.compareTo(current.next.data);
			if (comparingResult > 0) {
				E temp = current.data;
				current.data = current.next.data;
				current.next.data = temp;
			}
			current = current.next;
		}
	}

	/**
	 * Returns the element from the given index. The element is removed from the
	 * list.
	 * 
	 * @param idx index to remove element from
	 * @return element at given index
	 * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
	 */
	@Override
	public E remove(int idx) {
		checkIndex(idx);
		E removed = null;
		if (idx == 0) {
			removed = front.data;
			front = front.next;
		} else {
			ListNode current = front;
			for (int i = 0; i < idx - 1; i++) {
				current = current.next;
			}
			removed = current.next.data;
			current.next = current.next.next;
		}
		size--;
		return removed;
	}

	/**
	 * This method checks the current index
	 * 
	 * @param idx index input of the index currently being checked
	 * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
	 * 
	 */
	private void checkIndex(int idx) {
		if (idx < 0 || idx >= size()) {
			throw new IndexOutOfBoundsException("Invalid index.");
		}
	}

	/**
	 * Returns true if the element is in the list.
	 * 
	 * @param element element to search for
	 * @return true if element is found
	 */
	@Override
	public boolean contains(E element) {
		boolean isInList = false;
		ListNode current = front;
		for (int i = 0; i < size; i++) {
			if (element.equals(current.data)) {
				isInList = true;
			}
			current = current.next;
		}
		return isInList;
	}

	/**
	 * Returns the element at the given index.
	 * 
	 * @param idx index of the element to retrieve
	 * @return element at the given index
	 * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
	 */
	@Override
	public E get(int idx) {
		checkIndex(idx);
		ListNode current = front;
		for (int i = 0; i < idx; i++) {
			current = current.next;
		}
		return current.data;
	}

	/**
	 * Returns the number of elements in the list.
	 * 
	 * @return number of elements in the list
	 */
	@Override
	public int size() {
		return size;
	}

	/**
	 * The ListNode represents an element in the SortedList and has a next element
	 * and it's data
	 *
	 */
	private class ListNode {
		/** ListNode's data */
		public E data;
		/** ListNode's reference to the next ListNode */
		public ListNode next;

		/**
		 * Constructs a new ListNode that holds data only with no reference to the next
		 * ListNode.
		 * 
		 * @param data used to construct the ListNode
		 */
		public ListNode(E data) {
			this(data, null);
		}

		/**
		 * Constructs a new ListNode that holds data and a reference to the next
		 * ListNode.
		 * 
		 * @param data used to construct the ListNode
		 * @param next reference to the next ListNode
		 */
		public ListNode(E data, ListNode next) {
			this.data = data;
			this.next = next;
		}

	}
}
