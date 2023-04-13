/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.io;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import edu.ncsu.csc216.wolf_tickets.model.group.Group;
import edu.ncsu.csc216.wolf_tickets.model.tickets.AbstractCategory;
import edu.ncsu.csc216.wolf_tickets.model.tickets.ActiveTicketList;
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
	 * @throws FileNotFoundException if file is not found
	 */
	public static Group readGroupFile(File groupFile) {
		Scanner fileReader = null;
		Group group = null;
//		ISortedList<Category> categories = new SortedList<Category>();
		Category category;

		try {
			fileReader = new Scanner(groupFile);
		} catch (FileNotFoundException e) {
			throw new IllegalArgumentException("Unable to load file.");
		}

		String object = null;
		object = fileReader.nextLine() + "\n";
		while (fileReader.hasNextLine()) {
			object = object + fileReader.nextLine() + "\n";
		}
		if (object.substring(0, 1).equals("!")) {
			Scanner categoryReader = new Scanner(object);
			categoryReader.useDelimiter("\n");
			String groupName = categoryReader.next();
			group = new Group(groupName.substring(2, groupName.length()));
			categoryReader.useDelimiter("\\r?\\n?[#]");

			String categoryToken = null;

			while (categoryReader.hasNext()) {
				categoryToken = categoryReader.next();
				try {
					category = processCategory(categoryToken);
//					categories.add(category);
					group.addCategory(category);
				} catch (Exception e) {
					categoryReader.close();
					return group;
				}
			}

			categoryReader.close();
		}
		else {
			fileReader.close();
			throw new IllegalArgumentException("Unable to load file.");
		}
		fileReader.close();
		group.setCurrentCategory(ActiveTicketList.ACTIVE_TASKS_NAME);
		return group;

	}

	/**
	 * Extracts correct data from a line of text representing a category in a
	 * groupFile
	 * 
	 * @param categoryText text representing category data
	 * @return Category data based on the categoryText parameter
	 */
	private static Category processCategory(String categoryText) {
		Category category = null;
		Scanner categoryInfoReader = new Scanner(categoryText);

		categoryInfoReader.useDelimiter(",");
		processTicket(category, categoryText);
		String categoryName = null;
		String completedCountString = null;
		int completedCount = 0;
		//SwapList<Ticket> tickets = null;

		categoryName = categoryInfoReader.next();
		categoryName = categoryName.trim();
		categoryInfoReader.useDelimiter("\n");
		completedCountString = categoryInfoReader.next();
		completedCountString = completedCountString.trim();
		completedCountString = completedCountString.replaceAll(",", "");
		completedCount = Integer.parseInt(completedCountString);

		category = new Category(categoryName, completedCount);

		Scanner ticketReader = null;
		String ticketText = null;
		ticketReader = new Scanner(categoryText);
		ticketReader.useDelimiter("\n");
		ticketReader.next();

		ticketReader.useDelimiter("\\r?\\n?[*]");

		while (ticketReader.hasNext()) {
			ticketText = ticketReader.next();
			try {
				category.addTicket(processTicket(category, ticketText));
			} catch (Exception e) {
				// Do nothing
			}

		}
		categoryInfoReader.close();
		ticketReader.close();
		return category;
	}

	/**
	 * Extracts correct data from a line of text representing a ticket in a
	 * groupFile
	 * 
	 * @param ticketText text representing ticket data
	 * @param category   is the category to which the ticket data from ticketText
	 *                   belongs to
	 * @return Ticket data based on ticketText parameter
	 */
	private static Ticket processTicket(AbstractCategory category, String ticketText) {
		String ticketName = null;
		String ticketDetails = null;
		boolean active = false;
		String ticketInfo = null;
		Ticket ticket = null;

		Scanner ticketReader = null;
		Scanner ticketInfoReader = null;

		ticketReader = new Scanner(ticketText);
		ticketReader.useDelimiter("\\n");
		ticketInfo = ticketReader.next();
		ticketDetails = ticketReader.next();

		ticketInfoReader = new Scanner(ticketInfo);
		ticketInfoReader.useDelimiter(",");
		ticketName = ticketInfoReader.next();
		if (ticketInfoReader.hasNext()) {
			active = true;
		}
		
		ticketName = ticketName.substring(1);
		ticketReader.close();
		ticketInfoReader.close();
		try {
			ticket = new Ticket(ticketName, ticketDetails, active);
		} catch (Exception e) {
			return null;
		}
		return ticket;
		
	}
}