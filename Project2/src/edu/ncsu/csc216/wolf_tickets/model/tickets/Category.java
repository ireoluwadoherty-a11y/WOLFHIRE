/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.tickets;

/**
 * Manages the data within each category. Categories contains an ISwapList of
 * Tickets which can be returned as a 2d array
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class Category extends AbstractCategory implements Comparable<Category> {

	/**
	 * Category Constructor with given name and index of the ticket
	 * 
	 * @param categoryName name of category
	 * @param i            number of tickets
	 */
	public Category(String categoryName, int i) {
		super(categoryName, i);
	}

	/**
	 * This method returns a 2D String array where the first column is the priority
	 * of the Ticket, which is the index of the ticket in the list of tickets, and
	 * the name of the Ticket.
	 * 
	 * @return 2D String array of Tickets
	 */
	@Override
	public String[][] getTicketsAsArray() {
		String[][] ticketsArray = new String[super.getTickets().size()][2];
		for (int i = 0; i < super.getTickets().size(); i++) {
			ticketsArray[i][0] = Integer.toString(i);
			ticketsArray[i][1] = getTickets().get(i).getTicketName();
		}
		return ticketsArray;
	}

	/**
	 * This method compares the names of the Categories.
	 * 
	 * @return number of the categories
	 */
	@Override
	public int compareTo(Category o) {
		return super.getCategoryName().toLowerCase().compareTo(o.getCategoryName().toLowerCase());
	}

}
