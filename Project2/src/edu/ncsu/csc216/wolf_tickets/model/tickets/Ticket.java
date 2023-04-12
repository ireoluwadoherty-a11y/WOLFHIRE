/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.tickets;

import edu.ncsu.csc216.wolf_tickets.model.util.SwapList;

/**
 * Manages the data of a ticket. Each Ticket has a name, description, and a
 * boolean that determines weather or not it is active. Tickets are stored in
 * categories, and this class can access the name of the category the ticket is
 * stored in.
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class Ticket {
	/** TicketName information */
	private String ticketName;
	/** Description of Ticket Information */
	private String ticketDescription;
	/** Checking if Ticket is Active */
	private boolean active;
	/** Categories Object */
	SwapList<AbstractCategory> categories;

	/**
	 * Ticket Constructor
	 * 
	 * @param ticketName    name of Ticket
	 * @param ticketDetails details of Ticket
	 * @param active        Ticket Status
	 */
	public Ticket(String ticketName, String ticketDetails, boolean active) {
		setTicketName(ticketName);
		setTicketDescription(ticketDetails);
		setActive(active);
		categories = new SwapList<AbstractCategory>();
	}

	/**
	 * This method gets the name of Ticket
	 * 
	 * @return the ticketName
	 */
	public String getTicketName() {
		return ticketName;
	}

	/**
	 * This method sets the Ticket name
	 * 
	 * @param ticketName the ticketName to set
	 */
	public void setTicketName(String ticketName) {
		if ("".equals(ticketName) || ticketName == null) {
			throw new IllegalArgumentException("Incomplete ticket information.");
		}
		this.ticketName = ticketName;
	}

	/**
	 * This method gets the Ticket Description
	 * 
	 * @return the ticketDescription
	 */
	public String getTicketDescription() {
		return ticketDescription;
	}

	/**
	 * This method sets the Ticket Description
	 * 
	 * @param ticketDescription the ticketDescription to set
	 */
	public void setTicketDescription(String ticketDescription) {
		if (ticketDescription == null) {
			throw new IllegalArgumentException("Incomplete ticket information.");
		}
		this.ticketDescription = ticketDescription;
	}

	/**
	 * This method checks if the Ticket is active or not
	 * 
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * This methods set the ticket to active
	 * 
	 * @param active the active to set
	 */
	public void setActive(boolean active) {
		this.active = active;
	}

	/**
	 * This method get the name of Category. Returns an empty String if categories
	 * is null, empty, or the name of the first category is empty
	 * 
	 * @return the name of Category or an empty String if categories is null, empty,
	 *         or the name of the first category is empty
	 */
	public String getCategoryName() {
		if (categories == null || categories.size() == 0 || "".equals(categories.get(0).getCategoryName())) {
			return "";
		}
		return categories.get(0).getCategoryName();
	}

	/**
	 * If the AbstractCategory is NOT already registered with the Ticket the
	 * AbstractCategory is added to the end of the categories field.
	 * 
	 * @param category input category being checked for registry
	 */
	public void addCategory(AbstractCategory category) {
		if (category == null) {
			throw new IllegalArgumentException("Incomplete ticket information.");
		}
		
		boolean categoryIsAlreadyRegistered = false;
		for (int i = 0; i < categories.size(); i++) {
			if (category == categories.get(i)) {
				categoryIsAlreadyRegistered = true;
			}
		}
		
		if(!categoryIsAlreadyRegistered) {
			categories.add(category);
		}
		
	}

	/**
	 * This method will complete the Ticket and notify the categories by sharing the
	 * current Ticket instance via the Category.completeTicket(Ticket) method.
	 */
	public void completeTicket() {
		setActive(false);
		completeTicket();
		
//		
//		Ticket ticket = new Ticket(this.ticketName, this.ticketDescription, this.active);
//		for (int i = 0; i < categories.size(); i++) {
//			for(int j = 0; j < categories.get(i).getTickets().size(); j++) {
//				categories.get(i).getTicket(j);
//			}
//			categories.get(i).completeTicket(ticket);
//		}
	}

	/**
	 * This method returns a string representation of the Ticket for printing to a
	 * file.
	 * 
	 * @return string representation of Ticket
	 */
	public String toString() {
		String activeLine;
		if (isActive()) {
			activeLine = "* " + getTicketName() + "," + "active" + "\n";
		} else {
			activeLine = "* " + getTicketName() + "\n";
		}
		String description = getTicketDescription() + "\n";
		String str = activeLine + description + "\n";
		return str;
	}

}
