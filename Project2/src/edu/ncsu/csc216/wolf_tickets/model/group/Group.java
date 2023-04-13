/**
 * 
 */
package edu.ncsu.csc216.wolf_tickets.model.group;

import java.io.File;

import edu.ncsu.csc216.wolf_tickets.model.io.GroupWriter;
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
		categories = new SortedList<Category>();
		activeTicketList = new ActiveTicketList();
		currentCategory = activeTicketList;
		isChanged = true;
	}

	/**
	 * This method save Groups from file
	 * 
	 * @param groupFile file to be saved
	 */
	public void saveGroup(File groupFile) {
		GroupWriter.writeGroupFile(groupFile, groupName, categories);
		isChanged = false;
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
		if (groupName == null || "".equals(groupName) || "Active Tickets".equals(groupName)) {
			throw new IllegalArgumentException("Invalid name.");
		}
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
		if (changed) {
			isChanged();
		} 
	}

	/**
	 * This method adds Category to list of categories
	 * 
	 * @param category retrieved from Category
	 */
	public void addCategory(Category category) {
		Category category1 = new Category(category.getCategoryName(), category.getCompletedCount());
		for (int i = 0; i < categories.size(); i++) {
			String name = categories.get(i).getCategoryName();
			if (name.toLowerCase().equals(category.getCategoryName().toLowerCase())) {
				throw new IllegalArgumentException("Invalid name.");
			}
		}
		if (category.getCategoryName().toLowerCase().equals(ActiveTicketList.ACTIVE_TASKS_NAME.toLowerCase())) {
			throw new IllegalArgumentException("Invalid name.");
		}
		categories.add(category1);
		setCurrentCategory(category.getCategoryName());
		isChanged = true;
	}

	/**
	 * This method returns a list of category names
	 * 
	 * @return Category names in string array
	 */
	public String[] getCategoriesNames() {
		String[] categoryNames = new String[categories.size() + 1];
		categoryNames[0] = "Active Tickets";
		for (int i = 1; i < categories.size() + 1; i++) {
			categoryNames[i] = categories.get(i - 1).getCategoryName();
		}
		return categoryNames;
	}

	/**
	 * Gets the activeTicketList
	 */
	private void getActiveTicketList() {
		activeTicketList.clearTickets();

		for (int i = 0; i < categories.size(); i++) {
			Category category = categories.get(i);
			for (int j = 0; j < category.getTickets().size(); j++) {
				Ticket ticket = category.getTickets().get(j);
				if (ticket.isActive()) {
					activeTicketList.addTicket(ticket);
				}
			}
		}

	}

	/**
	 * Sets the currentCategory to AbstractCategory with the given name
	 * 
	 * @param categoryName string value of the Category name to set
	 */
	public void setCurrentCategory(String categoryName) {

		boolean categoryFound = false;
		for (int i = 0; i < categories.size(); i++) {
			if (categories.get(i).getCategoryName().equals(categoryName)) {
				currentCategory = categories.get(i);
				categoryFound = true;
				break;
			}

		}

		if (!categoryFound) {
			getActiveTicketList();
			currentCategory = activeTicketList;

		}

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
		if (ActiveTicketList.ACTIVE_TASKS_NAME.equals(currentCategory.getCategoryName())) {
			throw new IllegalArgumentException("The Active Tickets list may not be edited.");
		}
		if (ActiveTicketList.ACTIVE_TASKS_NAME.equals(categoryName)) {
			throw new IllegalArgumentException("Invalid name.");
		}

		for (int i = 0; i < categories.size(); i++) {
			if (categoryName.equalsIgnoreCase(categories.get(i).getCategoryName())) {
				throw new IllegalArgumentException("Invalid name.");
			}
		}
		Category currentStorage = (Category) getCurrentCategory();
		removeCategory();
		currentStorage.setCategoryName(categoryName);
		addCategory(currentStorage);
		isChanged = true;
	}

	/**
	 * method removes the current category
	 */
	public void removeCategory() {
		if (ActiveTicketList.ACTIVE_TASKS_NAME.equals(currentCategory.getCategoryName())) {
			throw new IllegalArgumentException("The Active Tickets list may not be deleted.");
		}
		for (int i = 0; i < categories.size(); i++) {
			if (currentCategory.getCategoryName().equals(categories.get(i).getCategoryName())) {
				categories.remove(i);
				break;
			}
		}
		currentCategory = activeTicketList;
		isChanged = true;
	}

	/**
	 * method to add Tickets to Ticket
	 * 
	 * @param t Ticket received that is being added
	 */
	public void addTicket(Ticket t) {
		if (currentCategory instanceof Category) {
			currentCategory.addTicket(t);
			getActiveTicketList();
			isChanged = true;
		}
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
		if (currentCategory instanceof Category) {
			currentCategory.getTicket(idx).setTicketName(ticketName);
			currentCategory.getTicket(idx).setTicketDescription(ticketDescription);
			currentCategory.getTicket(idx).setActive(active);
			if (currentCategory.getTicket(idx).isActive()) {
				getActiveTicketList();
			}
			isChanged = true;
		}

	}

}
