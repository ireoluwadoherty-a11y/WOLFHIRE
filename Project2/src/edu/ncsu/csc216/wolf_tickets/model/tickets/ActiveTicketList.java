/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.tickets;

/**
 * Manages the active ticket list. This is a category containing an ISwapList of
 * the active tickets that will always be named "Active Tickets" and that is
 * always constructed with no active tickets.
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class ActiveTicketList extends AbstractCategory {
	/** Constant holding the name of the Active Tickets list */
	public static final String ACTIVE_TASKS_NAME = "Active Tickets";

	/**
	 * Constructs the ActiveTicketList with the expected name an no completed
	 * tickets.
	 */
	public ActiveTicketList() {
		super(ACTIVE_TASKS_NAME, 0);
	}

	/**
	 * Adds a ticket to a category
	 * 
	 * @param t Ticket to be added
	 */
	@Override
	public void addTicket(Ticket t) {

	}

	/**
	 * Sets the categoryName
	 * 
	 * @param categoryName the categoryName to set
	 */
	@Override
	public void setCategoryName(String categoryName) {
		this.categoryName = ACTIVE_TASKS_NAME;
	}

	/**
	 * This method returns 2D String array where the first column is the name of the
	 * Category that the Ticket belongs to (or at least the Category at index 0) and
	 * the name of the Ticket.
	 * 
	 * @returns a string double array of writing tickets as an array
	 */
	@Override
	public String[][] getTicketsAsArray() {
		return null;
	}

	/**
	 * Clears the ActiveTicketList of all tickets
	 */
	public void clearTickets() {

	}

}
