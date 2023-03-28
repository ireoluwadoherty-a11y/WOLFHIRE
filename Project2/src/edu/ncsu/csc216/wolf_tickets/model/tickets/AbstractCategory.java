/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.tickets;

import edu.ncsu.csc216.wolf_tickets.model.util.SwapList;

/**
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class AbstractCategory {
	/** category Name */
	String categoryName;
	/** count of completedTicket */
	int completedCount;
	/** tickets object */
	SwapList<Ticket> tickets;
	
	/**
	 * Sets the fields from the parameters and constructs a SwapList for the tickets
	 * 
	 * @param categoryName name of String category coming in 
	 * @param completedCount amount of Completed Tickets coming in 
	 */
	public AbstractCategory(String categoryName, int completedCount) {
		
	}
	
	
	

}
