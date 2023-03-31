/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.io;

import java.io.File;

import edu.ncsu.csc216.wolf_tickets.model.group.Group;
import edu.ncsu.csc216.wolf_tickets.model.tickets.AbstractCategory;
import edu.ncsu.csc216.wolf_tickets.model.tickets.Category;
import edu.ncsu.csc216.wolf_tickets.model.tickets.Ticket;

/**
 * Reads files for the Group class
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class GroupReader {
	/**
	 * Reads properly formatted group file
	 * 
	 * @param groupFile file to be read
	 * @return group data in the file
	 */
	public static Group readGroupFile(File groupFile) {
		return null;
	}

	/**
	 * Extracts correct data from a line of text representing a category in a
	 * groupFile
	 * 
	 * @param categoryText text representing category data
	 * @return Category data based on the categoryText parameter
	 */
	private Category processCategory(String categoryText) {
		//this is wrong I just wrote this to take the unused comment away
		AbstractCategory category = null;
		processTicket(category, categoryText);
		return null;
	}

	/**
	 * Extracts correct data from a line of text representing a ticket in a
	 * groupFile
	 * 
	 * @param ticketText text representing ticket data
	 * @param category is the category to which the ticket data from ticketText belongs to
	 * @return Ticket data based on ticketText parameter
	 */
	private Ticket processTicket(AbstractCategory category, String ticketText) {
		//this is wrong I just wrote this to take the unused comment away
		processCategory(ticketText);
		return null;
	}
}
