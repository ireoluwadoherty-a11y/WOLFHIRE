/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.tickets;

/**
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class Category extends AbstractCategory implements Comparable<Category>{

	public Category(String categoryName, int i) {
		super(categoryName, i);
	}
	
	@Override
	public String[][] getTicketsAsArray() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int compareTo(Category o) {
		// TODO Auto-generated method stub
		return 0;
	}

	

}
