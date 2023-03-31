/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.util;

/**
 * Array based list that allows the order of the objects within to be changed.
 * Objects can be swapped with the object that comes immediately before them,
 * immediately after them, the front object, or the back object.
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 * @param <E> a generic type parameter
 */
public class SwapList<E> implements ISwapList<E> {
	/** Constant value initializing the size of list */
	private static final int INITIAL_CAPACITY = 10;
	/** The size of the list */
	private int size;
	/** Array of E list object */
	private E[] list;

	/**
	 * SwapList constructor, sets size to zero and creates a new list of object.
	 * List in execution order (by index)
	 */
	@SuppressWarnings("unchecked")
	public SwapList() {
		size = 0;
		list = (E[]) new Object[INITIAL_CAPACITY];
	}

	/**
	 * Adds the element to the end of the list.
	 * 
	 * @param element element to add
	 * @throws NullPointerException if element is null
	 */
	@Override
	public void add(E element) {
		if (element == null) {
			throw new NullPointerException("Cannot add null element.");
		}

		if (size == 0) {
			this.list[0] = element;
			checkCapacity(size + 1);
			return;
		}
		if (size == list.length - 1) {
			@SuppressWarnings("unchecked")
			E[] element1 = (E[]) new Object[list.length * 2];
			for (int i = 0; i < size; i++) {
				element1[i] = list[i];
			}
			this.list = element1;
		}

		for (int i = 0; i < list.length - 1; i++) {
			if (list[i] != null && list[i + 1] == null) {
				checkCapacity(size + 1);
				list[i + 1] = element;
				return;
			}
		}
	}

	/**
	 * This method checks the capacity of the array
	 * 
	 * @param i input size parameter once size changes
	 */
	private void checkCapacity(int i) {
		size = i;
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
		return null;
	}

	/**
	 * This method checks the index
	 * 
	 * @param idx input index parameter once index changes
	 * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
	 */
	private void checkIndex(int idx) {
		if (idx < 0 || idx >= size) {
			throw new IndexOutOfBoundsException("Invalid index.");
		}

	}

	/**
	 * Moves the element at the given index to index-1. If the element is already at
	 * the front of the list, the list is not changed.
	 * 
	 * @param idx index of element to move up
	 * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
	 */
	@Override
	public void moveUp(int idx) {
		checkIndex(idx);
		// iterate through list
		if (idx == 0) {
			// leaves list alone if element already at front
			return;
		}
		E element = list[idx];

		list[idx] = list[idx - 1]; // pushes element at index before idx to position at idx
		list[idx - 1] = element;
	}

	/**
	 * Moves the element at the given index to index+1. If the element is already at
	 * the end of the list, the list is not changed.
	 * 
	 * @param idx index of element to move down
	 * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
	 */
	@Override
	public void moveDown(int idx) {

	}

	/**
	 * Moves the element at the given index to index 0. If the element is already at
	 * the front of the list, the list is not changed.
	 * 
	 * @param idx index of element to move to the front
	 * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
	 */
	@Override
	public void moveToFront(int idx) {

	}

	/**
	 * Moves the element at the given index to size-1. If the element is already at
	 * the end of the list, the list is not changed.
	 * 
	 * @param idx index of element to move to the back
	 * @throws IndexOutOfBoundsException if the idx is out of bounds for the list
	 */
	@Override
	public void moveToBack(int idx) {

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
		return null;
	}

	/**
	 * Returns the number of elements in the list.
	 * 
	 * @return number of elements in the list
	 */
	@Override
	public int size() {
		return 0;
	}

}
