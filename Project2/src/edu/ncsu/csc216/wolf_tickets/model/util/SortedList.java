/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.util;

/**
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class SortedList<E extends Comparable<E>> implements ISortedList<E> {
	/* The size of the list */
	private int size;
	/* */
	private ListNode front;

	public SortedList() {

	}

	@Override
	public void add(E element) {
		// TODO Auto-generated method stub

	}

	@Override
	public E remove(int idx) {
		// TODO Auto-generated method stub
		return null;
	}

	private void checkIndex(int idx) {

	}

	@Override
	public boolean contains(E element) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public E get(int idx) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return 0;
	}

	public class ListNode {
		public E data;
		public ListNode next;

		public ListNode(E data) {
			this(data, null);
		}

		public ListNode(E data, ListNode next) {
			this.data = data;
			this.next = next;
		}

	}
}
