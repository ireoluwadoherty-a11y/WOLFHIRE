/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.tickets;

/**
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class Ticket {
	private String ticketName;
	private String ticketDescription;
	private boolean active;
	
	public Ticket(String ticketName, String ticketDetails, boolean active) {
		
	}

	/**
	 * @return the ticketName
	 */
	public String getTicketName() {
		return ticketName;
	}

	/**
	 * @param ticketName the ticketName to set
	 */
	public void setTicketName(String ticketName) {
		this.ticketName = ticketName;
	}

	/**
	 * @return the ticketDescription
	 */
	public String getTicketDescription() {
		return ticketDescription;
	}

	/**
	 * @param ticketDescription the ticketDescription to set
	 */
	public void setTicketDescription(String ticketDescription) {
		this.ticketDescription = ticketDescription;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param active the active to set
	 */
	public void setActive(boolean active) {
		this.active = active;
	}
	
	/**
	 * @return
	 */
	public String getCategoryName() {
		return "";
	}
	
	public void addCategory(AbstractCategory category) {
		
	}
	
	public void completeTicket() {
		
	}
	
	public String toString() {
		return "";
	}
	


}
