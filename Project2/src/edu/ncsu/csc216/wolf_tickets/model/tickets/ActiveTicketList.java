/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.tickets;

import edu.ncsu.csc216.wolf_tickets.model.util.SwapList;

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
		tickets = new SwapList<Ticket>();
	}

	/**
	 * Adds a ticket to a category
	 * 
	 * @param t Ticket to be added
	 */
	@Override
	public void addTicket(Ticket t) {
		if (t.isActive()) {
			tickets.add(t);
		} else if (!t.isActive()) {
			throw new IllegalArgumentException("Cannot add ticket to Active Tickets.");
		}
	}

	/**
	 * Sets the categoryName
	 * 
	 * @param categoryName the categoryName to set
	 */
	@Override
	public void setCategoryName(String categoryName) {

		if (categoryName == null || "".equals(categoryName)) {
			throw new IllegalArgumentException("The Active Tickets list may not be edited.");

		}
		if (categoryName.equals(ACTIVE_TASKS_NAME)) {
			super.setCategoryName(categoryName);
		} else {
			throw new IllegalArgumentException("The Active Tickets list may not be edited.");
		}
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
		String[][] ticketsArray = new String[super.getTickets().size()][2];
		Ticket ticket = new Ticket("name", "description", true);

		if (ticket.isActive()) {
			for (int i = 0; i < super.getTickets().size(); i++) {
				ticketsArray[i][0] = ACTIVE_TASKS_NAME;
				ticketsArray[i][1] = super.getTickets().get(i).getTicketName();
			}
		}
		if (!ticket.isActive()) {
			for (int i = 0; i < super.getTickets().size(); i++) {
				ticketsArray[i][0] = super.getTickets().get(i).getCategoryName();
				ticketsArray[i][1] = super.getTickets().get(i).getTicketName();
			}
			
		}
		return ticketsArray;
	}

	/**
	 * Clears the ActiveTicketList of all tickets
	 */
	public void clearTickets() {
		for (int i = super.getTickets().size() - 1; i >= 0; i--) {
			super.removeTicket(i);
		}
	}

}
