/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.group;

import java.io.File;

import edu.ncsu.csc216.wolf_tickets.model.tickets.AbstractCategory;
import edu.ncsu.csc216.wolf_tickets.model.tickets.ActiveTicketList;
import edu.ncsu.csc216.wolf_tickets.model.tickets.Category;
import edu.ncsu.csc216.wolf_tickets.model.tickets.Ticket;
import edu.ncsu.csc216.wolf_tickets.model.util.SortedList;

/**
 * Manages the data of a group object. Allows modification of a group's
 * parameters, as well as the categories and tickets within a group
 * 
 * @author Merilyn Thomas
 * @author Lyn Grimes
 *
 */
public class Group {
	/** Name of Group */
	private String groupName;
	/** isChanged object */
	private boolean isChanged;
	/** activeTicketList object */
	private ActiveTicketList activeTicketList;
	/** currentCategory object */
	private AbstractCategory currentCategory;
	/** categories in sortedList object */
	private SortedList<Category> categories;

	/**
	 * Group constructor
	 * 
	 * @param groupName name of the group
	 */
	public Group(String groupName) {
		setGroupName(groupName);
	}

	/**
	 * This method save Groups from file
	 * 
	 * @param groupFile file to be saved
	 */
	public void saveGroup(File groupFile) {

	}

	/**
	 * This method get the name of the group
	 * 
	 * @return name of the group
	 */
	public String getGroupName() {
		return groupName;
	}

	/**
	 * This method sets the name of the group
	 * 
	 * @param groupName name of Group being defined
	 */
	public void setGroupName(String groupName) {
		this.groupName = groupName;
	}

	/**
	 * Checks if group is changed
	 * 
	 * @return false if group is Changed
	 */
	public boolean isChanged() {
		return isChanged;
	}

	/**
	 * Sets changed variable to inputed value
	 * 
	 * @param changed true if group has been changed, false otherwise
	 */
	public void setChanged(boolean changed) {

	}

	/**
	 * This method adds Category to list of categories
	 * 
	 * @param category retrieved from Category
	 */
	public void addCategory(Category category) {

		categories.add(category);
	}

	/**
	 * This method returns a list of category names
	 * 
	 * @return Category names in string array
	 */
	public String[] getCategoriesNames() {
		return null;
	}

	/**
	 * Gets the activeTicketList
	 */
	private void getActiveTicketList() {

	}

	/**
	 * Sets the currentCategory to AbstractCategory with the given name
	 * 
	 * @param categoryName string value of the Category name to set
	 */
	public void setCurrentCategory(String categoryName) {

	}

	/**
	 * gets the currentCategory
	 * 
	 * @return currentCategory of AbstractCategory object
	 */
	public AbstractCategory getCurrentCategory() {
		return currentCategory;

	}

	/**
	 * edits the currentCategory
	 * 
	 * @param categoryName gets the string name of the currentCategory being edited
	 */
	public void editCategory(String categoryName) {

	}

	/**
	 * method removes the category selected
	 */
	public void removeCategory() {

		currentCategory = activeTicketList;

	}

	/**
	 * method to add Tickets to Ticket
	 * 
	 * @param t Ticket received that is being added
	 */
	public void addTicket(Ticket t) {

	}

	/**
	 * This method edits the ticket at the given index in the current category.
	 * 
	 * @param idx               current index given at the moment
	 * @param ticketName        name of ticket being edited
	 * @param ticketDescription description of the ticket being edited
	 * @param active            sees if the ticket being edited is active
	 */
	public void editTicket(int idx, String ticketName, String ticketDescription, boolean active) {
		getActiveTicketList();
	}

}
