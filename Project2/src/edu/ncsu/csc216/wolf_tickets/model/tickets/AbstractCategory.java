/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.tickets;

import edu.ncsu.csc216.wolf_tickets.model.util.ISwapList;
import edu.ncsu.csc216.wolf_tickets.model.util.SwapList;

/**
 * Abstract class at the top of the hierarchy for categories
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public abstract class AbstractCategory {
	/** category Name */
	String categoryName;
	/** count of completedTicket */
	int completedCount;
	/** tickets object */
	SwapList<Ticket> tickets;

	/**
	 * Sets the fields from the parameters and constructs a SwapList for the tickets
	 * 
	 * @param categoryName   name of String category coming in
	 * @param completedCount amount of Completed Tickets coming in
	 */
	public AbstractCategory(String categoryName, int completedCount) {
		setCategoryName(categoryName);
		if (completedCount < 0) {
			throw new IllegalArgumentException("Invalid completed count.");
		}
		this.completedCount = completedCount;
		tickets = new SwapList<Ticket>();
	}

	/**
	 * Gets the categoryName
	 * 
	 * @return the categoryName
	 */
	public String getCategoryName() {
		return categoryName;
	}

	/**
	 * Sets the categoryName
	 * 
	 * @param categoryName the categoryName to set
	 */
	public void setCategoryName(String categoryName) {
		if (categoryName == null || "".equals(categoryName)) {
			throw new IllegalArgumentException("Invalid name.");
		}
		this.categoryName = categoryName;
	}

	/**
	 * Gets the tickets
	 * 
	 * @return the tickets
	 */
	public ISwapList<Ticket> getTickets() {
		return this.tickets;
	}

	/**
	 * Gets the completedCount
	 * 
	 * @return the completedCount
	 */
	public int getCompletedCount() {
		return completedCount;
	}

	/**
	 * Adds a ticket to a category
	 * 
	 * @param t Ticket to be added
	 */
	public void addTicket(Ticket t) {
		t.addCategory(this);
		tickets.add(t);
	}

	/**
	 * Removes a ticket from a category
	 * 
	 * @param idx index of ticket to be removed
	 * 
	 * @return the ticket that is removed
	 */
	public Ticket removeTicket(int idx) {
		if (idx < 0 || idx >= tickets.size()) {
			throw new IndexOutOfBoundsException("Invalid index.");
		}
		Ticket ticket = (Ticket) tickets.remove(idx);
		return ticket;
	}

	/**
	 * Gets a ticket from a category
	 * 
	 * @param idx index of ticket to be gotten
	 * 
	 * @return the ticket that is gotten
	 */
	public Ticket getTicket(int idx) {
		if (idx < 0 || idx >= tickets.size()) {
			throw new IndexOutOfBoundsException("Invalid index.");
		}
		return tickets.get(idx);
	}

	/**
	 * Removes the given ticket and increments the completedCount
	 * 
	 * @param t ticket to be removed
	 */
	public void completeTicket(Ticket t) {
		for (int i = 1; i < tickets.size(); i++) {
			if (t == tickets.get(i)) {
				tickets.remove(i);
				completedCount++;
			}
			completedCount++;
		}
		
	}

	/**
	 * Returns a 2d array of the tickets
	 * 
	 * @return a 2d array of the tickets
	 */
	public abstract String[][] getTicketsAsArray();
}
