/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.tickets;

/**
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class ActiveTicketList extends AbstractCategory{
	/*Constant holding the name of the Active Tickets list */
	public static final String ACTIVE_TASKS_NAME = "Active Tickets";
	
	public ActiveTicketList() {
		super(ACTIVE_TASKS_NAME, 0);
		// TODO Auto-generated constructor stub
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
	 * @param categoryName the categoryName to set
	 */
	@Override
	public void setCategoryName(String categoryName) {
		this.categoryName = ACTIVE_TASKS_NAME;
	}

	@Override
	public String[][] getTicketsAsArray() {
		// TODO Auto-generated method stub
		return null;
	}
	
	public void clearTickets() {
		
	}

}
